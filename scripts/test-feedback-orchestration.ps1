#requires -Version 5.1
# No Docker or Maven required: exercise the QA wrapper using isolated stub scripts.
$ErrorActionPreference='Stop'
$temp=Join-Path ([IO.Path]::GetTempPath()) ("ct-feedback-test-"+[Guid]::NewGuid().ToString('N'))
$fakeScripts=Join-Path $temp 'scripts'
$fakeReports=Join-Path $temp 'reports'
New-Item -ItemType Directory -Force -Path $fakeScripts,$fakeReports | Out-Null
$ps=Join-Path $PSHOME 'powershell.exe'
try{
    Copy-Item -LiteralPath (Join-Path $PSScriptRoot 'test-v040.ps1') -Destination $fakeScripts
    @'
param([switch]$SkipDocker)
if(-not $SkipDocker){exit 3}
Write-Output 'Synthetic stdout must not become a truthy result.'
$p=Join-Path (Join-Path $PSScriptRoot '..\reports') 'new-labs.txt'
'fake labs' | Set-Content $p
Compress-Archive -Path $p -DestinationPath ([IO.Path]::ChangeExtension($p,'.zip'))
exit 7
'@ | Set-Content (Join-Path $fakeScripts 'test-learning-labs.ps1')
    @'
param([switch]$NoApp,[switch]$NoExplorer)
if(-not $NoApp -or -not $NoExplorer){exit 4}
Write-Output 'Synthetic diagnostic stdout'
$p=Join-Path (Join-Path $PSScriptRoot '..\reports') 'new-diagnostic.txt'
'fake diagnostic' | Set-Content $p
Compress-Archive -Path $p -DestinationPath ([IO.Path]::ChangeExtension($p,'.zip'))
exit 0
'@ | Set-Content (Join-Path $fakeScripts 'diagnostico.ps1')
    $old=Join-Path $fakeReports 'old.txt'
    'old report' | Set-Content $old
    Compress-Archive -Path $old -DestinationPath (Join-Path $fakeReports 'old.zip')
    & $ps -NoProfile -ExecutionPolicy Bypass -File (Join-Path $fakeScripts 'test-v040.ps1') -NoApp -SkipDocker | Out-Host
    if($LASTEXITCODE -ne 1){throw 'Wrapper must return failure when one step fails'}
    $combined=@(Get-ChildItem -LiteralPath $fakeReports -Filter 'CodeTrace-v040-feedback-*.zip' -File)
    if($combined.Count -ne 1){throw 'Expected exactly one combined ZIP'}
    $unpacked=Join-Path $temp 'unpacked'
    Expand-Archive -LiteralPath $combined[0].FullName -DestinationPath $unpacked
    $summary=Get-Content -LiteralPath (Join-Path $unpacked 'result.txt') -Raw
    if($summary -notmatch 'Learning labs FAILED' -or $summary -notmatch 'CodeTrace diagnostic PASS'){
        throw "Unexpected summary: $summary"
    }
    if(-not (Test-Path (Join-Path $unpacked 'new-labs.zip')) -or
       -not (Test-Path (Join-Path $unpacked 'new-diagnostic.zip')) -or
       (Test-Path (Join-Path $unpacked 'old.zip'))){
        throw 'Combined ZIP must contain only reports from the current invocation'
    }
    Write-Host 'Feedback orchestration regression passed'
}finally{
    Remove-Item -LiteralPath $temp -Recurse -Force
}
# The synthetic child deliberately exits 1; do not propagate that tested failure.
exit 0
