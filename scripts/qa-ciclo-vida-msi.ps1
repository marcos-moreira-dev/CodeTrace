#Requires -Version 5.1
[CmdletBinding()]
param([Parameter(Mandatory=$true)][string]$MsiPath)
$ErrorActionPreference = "Stop"
# This is an integration fixture, NOT an uninstaller for users.
# Never run on a workstation, shared or self-hosted runner.
if ($env:GITHUB_ACTIONS -ne "true" -or $env:CODETRACE_QA_HOSTED -ne "github-hosted" -or
    [string]::IsNullOrWhiteSpace($env:RUNNER_TEMP)) {
    throw "Only the disposable GitHub-hosted lifecycle QA runner is supported."
}
$msi = (Resolve-Path -LiteralPath $MsiPath).Path
if ([IO.Path]::GetExtension($msi) -ne ".msi") { throw "Expected a candidate MSI" }
$logs = Join-Path $env:RUNNER_TEMP ("codetrace-msi-qa-" + [guid]::NewGuid().ToString("N"))
New-Item -ItemType Directory -Path $logs | Out-Null

# Obtain the exact MSI identity using the Windows Installer database API.
# Do not query Win32_Product or enumerate products by display name.
$installer = New-Object -ComObject WindowsInstaller.Installer
function Read-MsiProperty([string]$name) {
    if ($name -notin @("ProductCode", "UpgradeCode", "ProductVersion", "ProductName", "Manufacturer")) {
        throw "Unexpected property"
    }
    $db = $installer.GetType().InvokeMember("OpenDatabase", "InvokeMethod", $null,
        $installer, @($msi, 0))
    $sql = 'SELECT `Value` FROM `Property` WHERE `Property` = ''{0}''' -f $name
    $view = $db.GetType().InvokeMember("OpenView", "InvokeMethod", $null, $db, @($sql))
    try {
        [void]$view.GetType().InvokeMember("Execute", "InvokeMethod", $null, $view, $null)
        $record = $view.GetType().InvokeMember("Fetch", "InvokeMethod", $null, $view, $null)
        if ($null -eq $record) { return $null }
        return [string]$record.GetType().InvokeMember("StringData", "GetProperty", $null, $record, @(1))
    } finally {
        [void]$view.GetType().InvokeMember("Close", "InvokeMethod", $null, $view, $null)
        [void][Runtime.InteropServices.Marshal]::FinalReleaseComObject($view)
        [void][Runtime.InteropServices.Marshal]::FinalReleaseComObject($db)
    }
}
function Get-ProductState([string]$code) {
    return [int]$installer.GetType().InvokeMember("ProductState", "GetProperty", $null, $installer, @($code))
}
function Invoke-Msi([string]$arguments, [string]$phase) {
    $process = Start-Process -FilePath "$env:SystemRoot\System32\msiexec.exe" -ArgumentList $arguments -PassThru -Wait
    Write-Host "$phase exit code: $($process.ExitCode)"
    if ($process.ExitCode -ne 0) { throw "$phase failed: $($process.ExitCode)" }
}

$product = Read-MsiProperty "ProductCode"
$upgrade = Read-MsiProperty "UpgradeCode"
$version = Read-MsiProperty "ProductVersion"
$name = Read-MsiProperty "ProductName"
$vendor = Read-MsiProperty "Manufacturer"
if ($product -notmatch '^\{[0-9a-fA-F-]{36}\}$' -or
    $upgrade -notmatch '^\{[0-9a-fA-F-]{36}\}$' -or
    $name -ne "CodeTrace" -or $vendor -ne "Marcos Moreira") {
    throw "Unexpected MSI identity; nothing will be installed."
}
$installDir = Join-Path $env:ProgramFiles "CodeTrace"
if (Test-Path -LiteralPath $installDir) { throw "Install destination already exists." }
if ((Get-ProductState $product) -ne -1) { throw "Product already registered or unknown state." }

# Exact, newly created sentinels. Existing profile data is never adopted.
$profileRoot = Join-Path $env:USERPROFILE ".codetrace"
if (Test-Path -LiteralPath $profileRoot) { throw "Profile must be pristine for this test." }
$legacy = Join-Path $profileRoot "practice-library\v1"
$commands = Join-Path $profileRoot "commands"
New-Item -ItemType Directory -Path $legacy,$commands | Out-Null
$sentinels = @(
    (Join-Path $legacy "qa-reference.txt"),
    (Join-Path $commands "qa-command.ctcmd"),
    (Join-Path $logs "personal.ctrace")
)
foreach ($path in $sentinels) { [IO.File]::WriteAllText($path, "QA sentinel: do not remove") }
$hashes = @{}
foreach ($path in $sentinels) { $hashes[$path] = (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash }
function Assert-Sentinels {
    foreach ($path in $sentinels) {
        if (-not (Test-Path -LiteralPath $path -PathType Leaf) -or
            (Get-FileHash -LiteralPath $path -Algorithm SHA256).Hash -ne $hashes[$path]) {
            throw "Personal-data sentinel was changed: $path"
        }
    }
}
$evidence = [ordered]@{
    productCode = $product; upgradeCode = $upgrade; productVersion = $version
    installPassed = $false; uninstallPassed = $false; sentinelsPassed = $false
    installedLauncherRemoved = $false; installDirectoryRemoved = $false
    scope = "Fresh disposable Windows runner; MSI install/uninstall only; no GUI or upgrade certification"
}
try {
    $installLog = Join-Path $logs "install.log"
    Invoke-Msi "/i `"$msi`" /qn /norestart /L*v `"$installLog`"" "Install"
    if ((Get-ProductState $product) -ne 5) { throw "Installed product state not confirmed." }
    foreach ($relative in @("CodeTrace.exe", "app\CodeTrace.cfg", "runtime")) {
        if (-not (Test-Path -LiteralPath (Join-Path $installDir $relative))) {
            throw "Missing installed component: $relative"
        }
    }
    Assert-Sentinels
    $evidence.installPassed = $true
    $uninstallLog = Join-Path $logs "uninstall.log"
    Invoke-Msi "/x $product /qn /norestart /L*v `"$uninstallLog`"" "Uninstall"
    if ((Get-ProductState $product) -ne -1) { throw "Product registration remains." }
    $evidence.installedLauncherRemoved = -not (Test-Path -LiteralPath (Join-Path $installDir "CodeTrace.exe"))
    $evidence.installDirectoryRemoved = -not (Test-Path -LiteralPath $installDir)
    if (-not $evidence.installedLauncherRemoved -or -not $evidence.installDirectoryRemoved) {
        throw "Installed image residue remains."
    }
    $evidence.uninstallPassed = $true
    Assert-Sentinels
    $evidence.sentinelsPassed = $true
} finally {
    # Only this exact product, known absent at preflight; no registry search,
    # forced directory removal, or cleanup of any other software.
    try {
        if ((Get-ProductState $product) -eq 5) {
            Invoke-Msi "/x $product /qn /norestart /L*v `"$(Join-Path $logs 'cleanup.log')`"" "Fixture rollback"
        }
    } finally {
        $evidence | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $logs "evidence.json") -Encoding UTF8
        Write-Host "Evidence: $logs"
        [void][Runtime.InteropServices.Marshal]::FinalReleaseComObject($installer)
    }
}
