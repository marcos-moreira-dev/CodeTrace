#requires -Version 5.1
[CmdletBinding()]
param()
$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$lab = Join-Path $root 'learning-labs\javaFX21'
$reports = Join-Path $root 'reports'
$stamp = [Guid]::NewGuid().ToString('N')
$temp = Join-Path ([IO.Path]::GetTempPath()) "codetrace-capture-$stamp"
$images = Join-Path $temp 'screenshots'
$logs = Join-Path $temp 'logs'
New-Item -ItemType Directory -Force -Path $images,$logs,$reports | Out-Null
$oldCapture = $env:CODETRACE_CAPTURE_DIR
$oldWindow = $env:CODETRACE_CAPTURE_WINDOW
$env:CODETRACE_CAPTURE_WINDOW = "true"
$env:CODETRACE_CAPTURE_DIR = $images
$failed = $false
$apps = @(
  @('labs.inspector.InspectorApp','01-inspector'),
  @('labs.workspace.WorkspaceApp','02-workspace'),
  @('labs.explorer.ExplorerApp','03-explorer'),
  @('labs.monitor.MonitorApp','04-monitor'),
  @('labs.records.RecordsApp','05-records'),
  @('labs.media.MediaApp','06-media'),
  @('labs.drawing.DrawingApp','07-drawing'),
  @('labs.settings.SettingsApp','08-settings')
)
try {
  $mvn = (Get-Command mvn.cmd -ErrorAction Stop).Source
  $work = Join-Path $temp 'javaFX21'
  Copy-Item -LiteralPath $lab -Destination $work -Recurse
  Push-Location $work
  try {
    foreach ($app in $apps) {
      $class = $app[0]
      $name = $app[1]
      $log = Join-Path $logs "$name.log"
      try {
        $ErrorActionPreference = 'Continue'
        & $mvn '-B' "-Dmain.class=$class" 'compile' 'javafx:run' 2>&1 |
          ForEach-Object { "$_" } | Tee-Object -FilePath $log | Out-Host
        $code = $LASTEXITCODE
        $ErrorActionPreference = 'Stop'
        $image = Join-Path $images "$name.png"
        if ($code -ne 0 -or -not (Test-Path -LiteralPath $image)) {
          throw "Capture not generated: $class (exit $code)"
        }
        "$name PASS" | Add-Content (Join-Path $logs 'result.txt')
      } catch {
        $failed = $true
        "$name FAILED: $_" | Add-Content (Join-Path $logs 'result.txt')
      } finally {
        $ErrorActionPreference = 'Stop'
      }
    }
  } finally {
    Pop-Location
  }
  # Only real PNGs from the current run; include an illustrated Markdown gallery.
  $gallery = Join-Path $images 'README.md'
  @('# JavaFX 21 - Real execution screenshots','',
    'Captured from actual native windows, including the title bar and OS window controls.','') |
    Set-Content -LiteralPath $gallery -Encoding UTF8
  foreach ($app in $apps) {
    $name = $app[1]
    $image = Join-Path $images "$name.png"
    if (Test-Path -LiteralPath $image) {
      @("## $name",'',"![$name]($name.png)",'') |
        Add-Content -LiteralPath $gallery -Encoding UTF8
    } else {
      "Capture missing: $name" | Add-Content -LiteralPath $gallery -Encoding UTF8
    }
  }
  # Keep canonical Windows reference PNGs and their hashes untouched.
  # New screenshots belong exclusively to this diagnostic ZIP.
} catch {
  $failed = $true
  "$_" | Add-Content (Join-Path $logs 'result.txt')
} finally {
  $env:CODETRACE_CAPTURE_DIR = $oldCapture
  $env:CODETRACE_CAPTURE_WINDOW = $oldWindow
  $zip = Join-Path $reports "CodeTrace-javafx-captures-$stamp.zip"
  Compress-Archive -Path $logs,$images -DestinationPath $zip -Force
  Remove-Item -LiteralPath $temp -Recurse -Force
  Write-Host "Capture feedback: $zip"
}
if ($failed) { exit 1 }
