#Requires -Version 5.1
[CmdletBinding()]
param([Parameter(Mandatory=$true)][string]$ExePath,
      [Parameter(Mandatory=$true)][string]$ImagePath)
$ErrorActionPreference = "Stop"
if ($env:GITHUB_ACTIONS -ne "true" -or $env:CODETRACE_QA_HOSTED -ne "github-hosted" -or
    [string]::IsNullOrWhiteSpace($env:RUNNER_TEMP)) {
    throw "Only disposable GitHub-hosted Windows QA is supported."
}
$exe = (Resolve-Path -LiteralPath $ExePath).Path
$image = (Resolve-Path -LiteralPath $ImagePath).Path
if ([IO.Path]::GetFileName($exe) -notmatch '^CodeTrace-\d+\.\d+\.\d+\.exe$') {
    throw "Unexpected candidate name"
}
$install = Join-Path $env:ProgramFiles "CodeTrace"
$profile = Join-Path $env:USERPROFILE ".codetrace"
if ((Test-Path -LiteralPath $install) -or (Test-Path -LiteralPath $profile)) {
    throw "Runner is not pristine"
}
$logs = Join-Path $env:RUNNER_TEMP ("codetrace-exe-qa-" + [guid]::NewGuid().ToString("N"))
New-Item -ItemType Directory -Path $logs | Out-Null
$roots = @("HKLM:\SOFTWARE\Microsoft\Windows\CurrentVersion\Uninstall",
    "HKLM:\SOFTWARE\WOW6432Node\Microsoft\Windows\CurrentVersion\Uninstall",
    "HKCU:\SOFTWARE\Microsoft\Windows\CurrentVersion\Uninstall")
function Get-Registrations {
    $items = @()
    foreach ($root in $roots) {
        if (-not (Test-Path -LiteralPath $root)) { continue }
        foreach ($key in Get-ChildItem -LiteralPath $root) {
            $value = Get-ItemProperty -LiteralPath $key.PSPath -ErrorAction Stop
            if ($value.DisplayName -eq "CodeTrace") {
                $items += [pscustomobject]@{
                    key = $key.Name; code = $key.PSChildName
                    vendor = $value.Publisher; version = $value.DisplayVersion
                    location = $value.InstallLocation; windowsInstaller = $value.WindowsInstaller
                }
            }
        }
    }
    return $items
}
function Get-Association {
    $result = @()
    foreach ($key in @("HKLM:\SOFTWARE\Classes\.ctrace", "HKCU:\SOFTWARE\Classes\.ctrace")) {
        if (Test-Path -LiteralPath $key) {
            $item = Get-Item -LiteralPath $key
            $result += [pscustomobject]@{
                key = $key; defaultValue = $item.GetValue("")
                children = @($item.GetSubKeyNames() | Sort-Object)
            }
        }
    }
    return $result
}
if (@(Get-Registrations).Count -ne 0 -or @(Get-Association).Count -ne 0) {
    throw "Unexpected existing CodeTrace registration or association"
}
$legacy = Join-Path $profile "practice-library\v1"
$commands = Join-Path $profile "commands"
New-Item -ItemType Directory -Path $legacy,$commands | Out-Null
$sentinels = @((Join-Path $legacy "original.txt"),(Join-Path $commands "personal.ctcmd"),
    (Join-Path $logs "sesión personal.ctrace"),(Join-Path $logs "otro-programa.txt"))
$hashes = @{}
foreach ($file in $sentinels) {
    [IO.File]::WriteAllText($file,"CodeTrace lifecycle QA sentinel")
    $hashes[$file] = (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash
}
function Assert-Sentinels {
    foreach ($file in $sentinels) {
        if (-not (Test-Path -LiteralPath $file -PathType Leaf) -or
            (Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash -ne $hashes[$file]) {
            throw "Sentinel changed: $file"
        }
    }
}
$evidence = [ordered]@{
    exeSha256 = (Get-FileHash -LiteralPath $exe -Algorithm SHA256).Hash
    installPassed = $false; uninstallPassed = $false; sentinelsPassed = $false
    installedImageMatches = $false; associationInstalled = $false
    associationRemoved = $false; registration = $null; association = @()
    scope = "QA EXE snapshot; not historical upgrade, interactive GUI or full profile cleanup"
}
$product = $null
try {
    # jpackage EXE bootstrapper passes /quiet to Windows Installer.
    $p = Start-Process -FilePath $exe -ArgumentList "/quiet /norestart" -PassThru -Wait
    Write-Host "EXE install exit code: $($p.ExitCode)"
    if ($p.ExitCode -ne 0) { throw "EXE install failed: $($p.ExitCode)" }
    $items = @(Get-Registrations)
    if ($items.Count -ne 1) { throw "Expected one new registration" }
    $item = $items[0]
    $expectedVersion = [IO.Path]::GetFileNameWithoutExtension($exe).Substring("CodeTrace-".Length)
    if ($item.code -notmatch '^\{[0-9a-fA-F-]{36}\}$' -or
        $item.vendor -ne "Marcos Moreira" -or $item.windowsInstaller -ne 1 -or
        [version]$item.version -ne [version]$expectedVersion) {
        throw "Unexpected product identity; refusing automatic uninstall"
    }
    $product = $item.code
    $evidence.registration = $item
    foreach ($relative in @("CodeTrace.exe","app\CodeTrace.cfg","runtime")) {
        if (-not (Test-Path -LiteralPath (Join-Path $install $relative))) {
            throw "Missing installed component: $relative"
        }
    }
    $expectedHash = (Get-FileHash -LiteralPath (Join-Path $image "CodeTrace.exe") -Algorithm SHA256).Hash
    $installedHash = (Get-FileHash -LiteralPath (Join-Path $install "CodeTrace.exe") -Algorithm SHA256).Hash
    if ($expectedHash -ne $installedHash) { throw "Installed launcher differs from packaged image" }
    # The installed application must contain the exact validated packaged JAR.
    $imageJars = @(Get-ChildItem -LiteralPath (Join-Path $image "app") -Filter "codetrace-*.jar" -File)
    $installedJars = @(Get-ChildItem -LiteralPath (Join-Path $install "app") -Filter "codetrace-*.jar" -File)
    if ($imageJars.Count -ne 1 -or $installedJars.Count -ne 1 -or
        $imageJars[0].Name -ne $installedJars[0].Name -or
        (Get-FileHash -LiteralPath $imageJars[0].FullName -Algorithm SHA256).Hash -ne
        (Get-FileHash -LiteralPath $installedJars[0].FullName -Algorithm SHA256).Hash) {
        throw "Installed application JAR differs from verified image"
    }
    $evidence.installedJar = $installedJars[0].Name
    $evidence.installedJarSha256 = (Get-FileHash -LiteralPath $installedJars[0].FullName -Algorithm SHA256).Hash
    $evidence.installedImageMatches = $true
    $evidence.association = @(Get-Association)
    $evidence.associationInstalled = $evidence.association.Count -gt 0
    if (-not $evidence.associationInstalled) { throw "No .ctrace association registration observed" }
    Assert-Sentinels
    $evidence.installPassed = $true
    $uninstallLog = Join-Path $logs "uninstall.log"
    $args = '/x {0} /qn /norestart /L*v "{1}"' -f $product,$uninstallLog
    $p = Start-Process -FilePath "$env:SystemRoot\System32\msiexec.exe" -ArgumentList $args -PassThru -Wait
    if ($p.ExitCode -ne 0) { throw "Uninstall failed: $($p.ExitCode)" }
    if (@(Get-Registrations).Count -ne 0 -or (Test-Path -LiteralPath $install)) {
        throw "Installed image or registration remains"
    }
    $evidence.associationRemoved = @(Get-Association).Count -eq 0
    if (-not $evidence.associationRemoved) { throw ".ctrace association residue remains" }
    Assert-Sentinels
    $evidence.uninstallPassed = $true
    $evidence.sentinelsPassed = $true
} finally {
    # On error, preserve the entire evidence. This runner is disposable.
    # Do not adopt or remove any unidentified product.
    $evidence | ConvertTo-Json -Depth 6 | Set-Content -LiteralPath (Join-Path $logs "evidence.json") -Encoding UTF8
    Write-Host "Evidence: $logs"
}
