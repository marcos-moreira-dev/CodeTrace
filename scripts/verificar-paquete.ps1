#Requires -Version 5.1
<#
.SYNOPSIS
  Verifies a Windows CodeTrace portable image and its ZIP before publication.
.DESCRIPTION
  Static verification only: it does not start an interactive JavaFX process
  in a headless CI runner. A separate manual test on Windows is still required.
#>
[CmdletBinding()]
param(
    [string]$ImagePath = "dist/CodeTrace",
    [string]$ZipPath = "dist/CodeTrace-Windows-portable.zip",
    [switch]$RequireAngularEvidence
)
$ErrorActionPreference = "Stop"
$root = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
function Resolve-InRepository([string]$target) {
    if ([IO.Path]::IsPathRooted($target)) { return $target }
    return Join-Path $root $target
}
$image = Resolve-InRepository $ImagePath
$zip = Resolve-InRepository $ZipPath
$executable = Join-Path $image "CodeTrace.exe"
$runtime = Join-Path $image "runtime"
$app = Join-Path $image "app"
foreach ($required in @($executable, $runtime, $app, $zip)) {
    if (-not (Test-Path -LiteralPath $required)) {
        throw "Falta un archivo o directorio del paquete: $required"
    }
}
$jar = @(Get-ChildItem -LiteralPath $app -Filter "codetrace-*.jar" -File)
if ($jar.Count -ne 1) { throw "Se esperaba exactamente un JAR de CodeTrace." }
if (-not (Test-Path -LiteralPath (Join-Path $app "json-20260814.jar"))) {
    throw "Falta JSON-java actualizado (20260814) en la distribución."
}
if (Test-Path -LiteralPath (Join-Path $app "json-20170516.jar")) {
    throw "Dependencia JSON-java de 2017 obsoleta incluida por error."
}
foreach ($legal in @("CodeTrace-MIT.txt", "LICENSING.md", "THIRD-PARTY-NOTICES.md", "IBM-Plex-OFL.txt", "Twemoji-CC-BY-4.0.txt", "OpenJFX-GPLv2-Classpath.txt", "EmojiJava-MIT.txt", "Devicons-MIT.txt", "Feather-MIT.txt", "CommonMark-BSD-2-Clause.txt", "Ikonli-Apache-2.0.txt", "JSONJava-Public-Domain.txt")) {
    if (-not (Test-Path -LiteralPath (Join-Path (Join-Path $app "licenses") $legal) -PathType Leaf)) {
        throw "No se incluyó el aviso legal requerido: $legal"
    }
}
$zipInfo = Get-Item -LiteralPath $zip
if ($zipInfo.Length -lt 1048576) {
    throw "ZIP portable demasiado pequeño para contener un runtime Java."
}

Add-Type -AssemblyName System.IO.Compression.FileSystem
# Verify the actual packaged JAR, not only the checkout.
$jarArchive = [IO.Compression.ZipFile]::OpenRead($jar[0].FullName)
try {
    foreach ($asset in @(
        'practice/catalog.tsv',
        'practice-guides/java21/catalog.txt',
        'practice-guides/typescript/catalog.txt',
        'learning-labs/catalog.txt',
        'angular-labs/catalog.txt',
        'angular-labs/.codetrace-angular-study',
        'angular-labs/01-landing/app.html',
        'angular-labs/16-configuracion/DISENO.md',
        'learning-labs/javaFX21/screenshots/SHA256SUMS.txt',
        'learning-labs/postgresql18/units/10-indexes/exercise.sql',
        'learning-labs/spring-boot4/projects/06-modular-monolith/pom.xml'
    )) {
        $entry = $jarArchive.GetEntry($asset)
        if ($null -eq $entry -or $entry.Length -eq 0) { throw "Missing packaged resource: $asset" }
    }
    if ($RequireAngularEvidence) {
        $catalog = $jarArchive.GetEntry('angular-labs/catalog.txt')
        $reader = [IO.StreamReader]::new($catalog.Open())
        try { $paths = @($reader.ReadToEnd() -split '\r?\n' | Where-Object { $_.Trim() }) }
        finally { $reader.Dispose() }
        foreach ($name in $paths) {
            if ($null -eq $jarArchive.GetEntry("angular-labs/$name")) {
                throw "Missing packaged Angular reference: $name"
            }
        }
        $manifest = $jarArchive.GetEntry('angular-labs/CAPTURAS-SHA256.txt')
        if ($null -eq $manifest) { throw 'Missing Angular capture hashes' }
        $reader = [IO.StreamReader]::new($manifest.Open())
        try { $angularSums = @($reader.ReadToEnd() -split '\r?\n' | Where-Object { $_.Trim() }) }
        finally { $reader.Dispose() }
        if ($angularSums.Count -lt 32) { throw 'Expected at least 32 authentic Angular captures' }
        $projects = @($paths | Where-Object { $_ -match '/BUILD_ORDER\.md
    $reader = New-Object IO.StreamReader($sumsEntry.Open())
    try { $sums = @($reader.ReadToEnd() -split '\r?\n' | Where-Object { $_.Trim() }) }
    finally { $reader.Dispose() }
    if ($sums.Count -ne 8) { throw 'Expected eight original PNG checksums' }
    foreach ($line in $sums) {
        $parts = $line -split '\s+', 2
        $entry = $jarArchive.GetEntry("learning-labs/javaFX21/screenshots/$($parts[1])")
        if ($null -eq $entry) { throw "Missing packaged PNG: $($parts[1])" }
        $stream = $entry.Open()
        $sha = [Security.Cryptography.SHA256]::Create()
        try {
            $actual = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','').ToLowerInvariant()
            if ($actual -ne $parts[0]) { throw "PNG hash mismatch: $($parts[1])" }
        } finally { $stream.Dispose(); $sha.Dispose() }
    }
} finally { $jarArchive.Dispose() }
Write-Host "Packaged offline study resources and eight original PNG hashes verified."
$archive = [IO.Compression.ZipFile]::OpenRead($zip)
try {
    $entries = @($archive.Entries | ForEach-Object {
        $_.FullName.Replace('\', '/')
    })
    foreach ($suffix in @("/CodeTrace.exe", "/app/CodeTrace.cfg")) {
        if (-not @($entries | Where-Object { $_.EndsWith($suffix) }).Count) {
            throw "Falta '$suffix' dentro del ZIP."
        }
    }
    if (-not @($entries | Where-Object { $_ -like "*/runtime/*" }).Count) {
        throw "El ZIP no contiene el runtime Java de CodeTrace."
    }
    $zipJars = @($archive.Entries | Where-Object { $_.FullName.Replace('\', '/') -like "*/app/codetrace-*.jar" })
    if ($zipJars.Count -ne 1) { throw "El ZIP debe contener exactamente un JAR de CodeTrace." }
    $stream = $zipJars[0].Open()
    $sha = [Security.Cryptography.SHA256]::Create()
    try {
        $innerHash = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','')
        $diskHash = (Get-FileHash -LiteralPath $jar[0].FullName -Algorithm SHA256).Hash
        if ($innerHash -ne $diskHash) { throw 'JAR del ZIP diferente al JAR verificado.' }
    } finally { $stream.Dispose(); $sha.Dispose() }
    foreach ($legal in @("CodeTrace-MIT.txt", "LICENSING.md", "THIRD-PARTY-NOTICES.md", "IBM-Plex-OFL.txt", "Twemoji-CC-BY-4.0.txt", "OpenJFX-GPLv2-Classpath.txt", "EmojiJava-MIT.txt", "Devicons-MIT.txt", "Feather-MIT.txt", "CommonMark-BSD-2-Clause.txt", "Ikonli-Apache-2.0.txt", "JSONJava-Public-Domain.txt")) {
        if (-not @($entries | Where-Object { $_.EndsWith("/app/licenses/$legal") }).Count) {
            throw "El ZIP no contiene el aviso legal requerido: $legal"
        }
    }
} finally {
    $archive.Dispose()
}

$hashFile = "$zip.sha256"
if (-not (Test-Path -LiteralPath $hashFile)) {
    throw "Falta el archivo de integridad $hashFile"
}
$expected = ([IO.File]::ReadAllText($hashFile) -split '\s+')[0].Trim()
$calculated = (Get-FileHash -LiteralPath $zip -Algorithm SHA256).Hash
if ($expected -notmatch '^[a-fA-F0-9]{64}$' -or
        -not $expected.Equals($calculated, [StringComparison]::OrdinalIgnoreCase)) {
    throw "La huella SHA-256 del ZIP no coincide."
}
Write-Host "Paquete CodeTrace correcto: app, runtime, JAR y ZIP."
Write-Host "SHA-256: $calculated"
Write-Host "Verificación estructural aprobada; falta iniciar el EXE en Windows real."
 })
        if ($projects.Count -ne 16) { throw 'Expected sixteen Angular projects' }
        foreach ($guide in $projects) {
            $project = $guide -replace '/BUILD_ORDER\.md
    $reader = New-Object IO.StreamReader($sumsEntry.Open())
    try { $sums = @($reader.ReadToEnd() -split '\r?\n' | Where-Object { $_.Trim() }) }
    finally { $reader.Dispose() }
    if ($sums.Count -ne 8) { throw 'Expected eight original PNG checksums' }
    foreach ($line in $sums) {
        $parts = $line -split '\s+', 2
        $entry = $jarArchive.GetEntry("learning-labs/javaFX21/screenshots/$($parts[1])")
        if ($null -eq $entry) { throw "Missing packaged PNG: $($parts[1])" }
        $stream = $entry.Open()
        $sha = [Security.Cryptography.SHA256]::Create()
        try {
            $actual = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','').ToLowerInvariant()
            if ($actual -ne $parts[0]) { throw "PNG hash mismatch: $($parts[1])" }
        } finally { $stream.Dispose(); $sha.Dispose() }
    }
} finally { $jarArchive.Dispose() }
Write-Host "Packaged offline study resources and eight original PNG hashes verified."
$archive = [IO.Compression.ZipFile]::OpenRead($zip)
try {
    $entries = @($archive.Entries | ForEach-Object {
        $_.FullName.Replace('\', '/')
    })
    foreach ($suffix in @("/CodeTrace.exe", "/app/CodeTrace.cfg")) {
        if (-not @($entries | Where-Object { $_.EndsWith($suffix) }).Count) {
            throw "Falta '$suffix' dentro del ZIP."
        }
    }
    if (-not @($entries | Where-Object { $_ -like "*/runtime/*" }).Count) {
        throw "El ZIP no contiene el runtime Java de CodeTrace."
    }
    $zipJars = @($archive.Entries | Where-Object { $_.FullName.Replace('\', '/') -like "*/app/codetrace-*.jar" })
    if ($zipJars.Count -ne 1) { throw "El ZIP debe contener exactamente un JAR de CodeTrace." }
    $stream = $zipJars[0].Open()
    $sha = [Security.Cryptography.SHA256]::Create()
    try {
        $innerHash = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','')
        $diskHash = (Get-FileHash -LiteralPath $jar[0].FullName -Algorithm SHA256).Hash
        if ($innerHash -ne $diskHash) { throw 'JAR del ZIP diferente al JAR verificado.' }
    } finally { $stream.Dispose(); $sha.Dispose() }
    foreach ($legal in @("CodeTrace-MIT.txt", "LICENSING.md", "THIRD-PARTY-NOTICES.md", "IBM-Plex-OFL.txt", "Twemoji-CC-BY-4.0.txt", "OpenJFX-GPLv2-Classpath.txt", "EmojiJava-MIT.txt", "Devicons-MIT.txt", "Feather-MIT.txt", "CommonMark-BSD-2-Clause.txt", "Ikonli-Apache-2.0.txt", "JSONJava-Public-Domain.txt")) {
        if (-not @($entries | Where-Object { $_.EndsWith("/app/licenses/$legal") }).Count) {
            throw "El ZIP no contiene el aviso legal requerido: $legal"
        }
    }
} finally {
    $archive.Dispose()
}

$hashFile = "$zip.sha256"
if (-not (Test-Path -LiteralPath $hashFile)) {
    throw "Falta el archivo de integridad $hashFile"
}
$expected = ([IO.File]::ReadAllText($hashFile) -split '\s+')[0].Trim()
$calculated = (Get-FileHash -LiteralPath $zip -Algorithm SHA256).Hash
if ($expected -notmatch '^[a-fA-F0-9]{64}$' -or
        -not $expected.Equals($calculated, [StringComparison]::OrdinalIgnoreCase)) {
    throw "La huella SHA-256 del ZIP no coincide."
}
Write-Host "Paquete CodeTrace correcto: app, runtime, JAR y ZIP."
Write-Host "SHA-256: $calculated"
Write-Host "Verificación estructural aprobada; falta iniciar el EXE en Windows real."
, ''
            foreach ($name in @('package-lock.json', 'capturas/escritorio.png', 'capturas/movil.png')) {
                if ($null -eq $jarArchive.GetEntry("angular-labs/$project/$name")) {
                    throw "Missing verified evidence: $project/$name"
                }
            }
        }
        foreach ($line in $angularSums) {
            $parts = $line -split '\s+', 2
            $entry = $jarArchive.GetEntry("angular-labs/$($parts[1])")
            if ($null -eq $entry) { throw "Missing Angular PNG: $($parts[1])" }
            $stream = $entry.Open()
            $sha = [Security.Cryptography.SHA256]::Create()
            try {
                $actual = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','').ToLowerInvariant()
                if ($actual -ne $parts[0]) { throw "Angular PNG hash mismatch: $($parts[1])" }
            } finally { $stream.Dispose(); $sha.Dispose() }
        }
        Write-Host "Verified $($angularSums.Count) original Angular PNG hashes, 16 lockfiles and all catalog entries."
    }
    $sumsEntry = $jarArchive.GetEntry('learning-labs/javaFX21/screenshots/SHA256SUMS.txt')
    $reader = New-Object IO.StreamReader($sumsEntry.Open())
    try { $sums = @($reader.ReadToEnd() -split '\r?\n' | Where-Object { $_.Trim() }) }
    finally { $reader.Dispose() }
    if ($sums.Count -ne 8) { throw 'Expected eight original PNG checksums' }
    foreach ($line in $sums) {
        $parts = $line -split '\s+', 2
        $entry = $jarArchive.GetEntry("learning-labs/javaFX21/screenshots/$($parts[1])")
        if ($null -eq $entry) { throw "Missing packaged PNG: $($parts[1])" }
        $stream = $entry.Open()
        $sha = [Security.Cryptography.SHA256]::Create()
        try {
            $actual = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','').ToLowerInvariant()
            if ($actual -ne $parts[0]) { throw "PNG hash mismatch: $($parts[1])" }
        } finally { $stream.Dispose(); $sha.Dispose() }
    }
} finally { $jarArchive.Dispose() }
Write-Host "Packaged offline study resources and eight original PNG hashes verified."
$archive = [IO.Compression.ZipFile]::OpenRead($zip)
try {
    $entries = @($archive.Entries | ForEach-Object {
        $_.FullName.Replace('\', '/')
    })
    foreach ($suffix in @("/CodeTrace.exe", "/app/CodeTrace.cfg")) {
        if (-not @($entries | Where-Object { $_.EndsWith($suffix) }).Count) {
            throw "Falta '$suffix' dentro del ZIP."
        }
    }
    if (-not @($entries | Where-Object { $_ -like "*/runtime/*" }).Count) {
        throw "El ZIP no contiene el runtime Java de CodeTrace."
    }
    $zipJars = @($archive.Entries | Where-Object { $_.FullName.Replace('\', '/') -like "*/app/codetrace-*.jar" })
    if ($zipJars.Count -ne 1) { throw "El ZIP debe contener exactamente un JAR de CodeTrace." }
    $stream = $zipJars[0].Open()
    $sha = [Security.Cryptography.SHA256]::Create()
    try {
        $innerHash = [BitConverter]::ToString($sha.ComputeHash($stream)).Replace('-','')
        $diskHash = (Get-FileHash -LiteralPath $jar[0].FullName -Algorithm SHA256).Hash
        if ($innerHash -ne $diskHash) { throw 'JAR del ZIP diferente al JAR verificado.' }
    } finally { $stream.Dispose(); $sha.Dispose() }
    foreach ($legal in @("CodeTrace-MIT.txt", "LICENSING.md", "THIRD-PARTY-NOTICES.md", "IBM-Plex-OFL.txt", "Twemoji-CC-BY-4.0.txt", "OpenJFX-GPLv2-Classpath.txt", "EmojiJava-MIT.txt", "Devicons-MIT.txt", "Feather-MIT.txt", "CommonMark-BSD-2-Clause.txt", "Ikonli-Apache-2.0.txt", "JSONJava-Public-Domain.txt")) {
        if (-not @($entries | Where-Object { $_.EndsWith("/app/licenses/$legal") }).Count) {
            throw "El ZIP no contiene el aviso legal requerido: $legal"
        }
    }
} finally {
    $archive.Dispose()
}

$hashFile = "$zip.sha256"
if (-not (Test-Path -LiteralPath $hashFile)) {
    throw "Falta el archivo de integridad $hashFile"
}
$expected = ([IO.File]::ReadAllText($hashFile) -split '\s+')[0].Trim()
$calculated = (Get-FileHash -LiteralPath $zip -Algorithm SHA256).Hash
if ($expected -notmatch '^[a-fA-F0-9]{64}$' -or
        -not $expected.Equals($calculated, [StringComparison]::OrdinalIgnoreCase)) {
    throw "La huella SHA-256 del ZIP no coincide."
}
Write-Host "Paquete CodeTrace correcto: app, runtime, JAR y ZIP."
Write-Host "SHA-256: $calculated"
Write-Host "Verificación estructural aprobada; falta iniciar el EXE en Windows real."
