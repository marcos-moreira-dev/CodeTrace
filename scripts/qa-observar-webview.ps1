#Requires -Version 5.1
[CmdletBinding()]
param()
$ErrorActionPreference = "Stop"
$root = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
Set-Location -LiteralPath $root
$target = Join-Path $root "target"
$report = Join-Path $target "qa-webview"
New-Item -ItemType Directory -Path $report -Force | Out-Null
# Inventory only immediate children of known OS roots, plus bounded
# descendants of names explicitly associated with JavaFX/WebKit.
# No content reading, path adoption, removal or scanning other profiles.
$roots = @($target, $env:LOCALAPPDATA, $env:APPDATA, $env:TEMP, $env:USERPROFILE) |
    Where-Object { $_ -and (Test-Path -LiteralPath $_ -PathType Container) } |
    Select-Object -Unique
function Snapshot {
    $items = [System.Collections.Generic.List[object]]::new()
    foreach ($folder in $roots) {
        $top = @(Get-ChildItem -LiteralPath $folder -Force -ErrorAction Stop)
        foreach ($item in $top) {
            if ($item.FullName -eq $report) { continue }
            $items.Add([pscustomobject]@{path=$item.FullName; directory=$item.PSIsContainer;
                bytes=if($item.PSIsContainer){0}else{$item.Length};
                modified=$item.LastWriteTimeUtc.ToString("o"); reparse=[bool]($item.Attributes -band [IO.FileAttributes]::ReparsePoint)})
            if ($item.PSIsContainer -and $item.Name -match '(?i)javafx|webkit|webview|^\.?java$|^\.codetrace$' -and
                -not ($item.Attributes -band [IO.FileAttributes]::ReparsePoint)) {
                $queue = [System.Collections.Generic.Queue[object]]::new()
                $queue.Enqueue(@{path=$item.FullName; depth=0})
                $count = 0
                while ($queue.Count -gt 0 -and $count -lt 2048) {
                    $current = $queue.Dequeue()
                    foreach ($entry in Get-ChildItem -LiteralPath $current.path -Force -ErrorAction Stop) {
                        if (++$count -gt 2048) { break }
                        $reparse = [bool]($entry.Attributes -band [IO.FileAttributes]::ReparsePoint)
                        $items.Add([pscustomobject]@{path=$entry.FullName;directory=$entry.PSIsContainer;
                            bytes=if($entry.PSIsContainer){0}else{$entry.Length};
                            modified=$entry.LastWriteTimeUtc.ToString("o");reparse=$reparse})
                        if ($entry.PSIsContainer -and -not $reparse -and $current.depth -lt 3) {
                            $queue.Enqueue(@{path=$entry.FullName;depth=($current.depth+1)})
                        }
                    }
                }
            }
        }
    }
    return $items.ToArray()
}
$before = @(Snapshot)
$before | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $report "before.json") -Encoding UTF8
$exit = -1
try {
    & mvn -B -ntp "-Dtest=WebViewLifecycleProbeTest" "-Dcodetrace.webviewProbe=true" test
    $exit = $LASTEXITCODE
} finally {
    $after = @(Snapshot)
    $after | ConvertTo-Json -Depth 4 | Set-Content -LiteralPath (Join-Path $report "after.json") -Encoding UTF8
    $index = @{}
    foreach ($item in $before) { $index[$item.path] = $item }
    $changes = @(
        foreach ($item in $after) {
            if (-not $index.ContainsKey($item.path)) {
                [pscustomobject]@{change="new"; entry=$item}
            } elseif ($item.modified -ne $index[$item.path].modified -or $item.bytes -ne $index[$item.path].bytes) {
                [pscustomobject]@{change="changed"; entry=$item}
            }
        }
    )
    [ordered]@{mavenExit=$exit; roots=@($roots); changes=$changes;
        limitations="Bounded observation, concurrent OS/Maven changes possible; path change does not prove ownership; no cleanup performed"} |
        ConvertTo-Json -Depth 7 | Set-Content -LiteralPath (Join-Path $report "delta.json") -Encoding UTF8
}
if ($exit -ne 0) { throw "WebView probe failed ($exit)" }
if (-not (Test-Path -LiteralPath (Join-Path $report "engine-observation.txt") -PathType Leaf)) {
    throw "Missing engine evidence"
}
