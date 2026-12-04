#requires -Version 5.1
[CmdletBinding()]
param([switch]$NoApp, [switch]$SkipDocker, [switch]$CaptureJavaFX)

# One feedback bundle for the current invocation. Never archive old runs.
$ErrorActionPreference='Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$reports=Join-Path $root 'reports'
$run=[Guid]::NewGuid().ToString('N')
$temp=Join-Path ([IO.Path]::GetTempPath()) ("ct-v040-"+$run)
New-Item -ItemType Directory -Force -Path $reports,$temp | Out-Null
$feedback=Join-Path $reports ("CodeTrace-v040-feedback-"+$run+".zip")
$ps=Join-Path $PSHOME 'powershell.exe'
$summary=Join-Path $temp 'result.txt'
$failed=$false
$seen=@{}
Get-ChildItem -LiteralPath $reports -File -Filter '*.zip' | ForEach-Object {
    $seen[$_.FullName]=$true
}

function Invoke-Step([string]$label,[string]$file,[string[]]$options) {
    try {
        Write-Host ("=== "+$label+" ===")
        # Keep native stdout visible without leaking strings into this function's
        # Boolean return value (PowerShell functions return all pipeline output).
        & $ps -NoProfile -ExecutionPolicy Bypass -File (Join-Path $PSScriptRoot $file) @options | Out-Host
        $code=$LASTEXITCODE
        if($code -ne 0){throw "Exit code $code"}
        "$label PASS" | Add-Content -LiteralPath $summary
        return $true
    }catch{
        "$label FAILED: $_" | Add-Content -LiteralPath $summary
        return $false
    }
}

try {
    $labOptions=@()
    if($SkipDocker){$labOptions+= '-SkipDocker'}
    if(-not (Invoke-Step 'Learning labs' 'test-learning-labs.ps1' $labOptions)){$failed=$true}
    if($CaptureJavaFX){
        if(-not (Invoke-Step 'JavaFX captures' 'capture-javafx-archetypes.ps1' @())){$failed=$true}
    }else{
        'JavaFX capture skipped; original eight screenshots already bundled' | Add-Content -LiteralPath $summary
    }
    $diagnosticOptions=@('-NoExplorer')
    if($NoApp){$diagnosticOptions+= '-NoApp'}
    if(-not (Invoke-Step 'CodeTrace diagnostic' 'diagnostico.ps1' $diagnosticOptions)){$failed=$true}
}finally{
    # Only copy reports created by this invocation, without touching older files.
    $new=@(Get-ChildItem -LiteralPath $reports -File -Filter '*.zip' | Where-Object{
        -not $seen.ContainsKey($_.FullName)
    })
    foreach($file in $new){Copy-Item -LiteralPath $file.FullName -Destination $temp}
    "Overall failure: $failed" | Add-Content -LiteralPath $summary
    Compress-Archive -Path (Join-Path $temp '*') -DestinationPath $feedback -Force
    Remove-Item -LiteralPath $temp -Recurse -Force
    Write-Host "Combined feedback ZIP: $feedback"
}
if($failed){exit 1}
