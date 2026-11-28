$ErrorActionPreference = 'Stop'
[Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12
$downloads = Join-Path $HOME 'Downloads'
try {
    $key = 'HKCU:\Software\Microsoft\Windows\CurrentVersion\Explorer\User Shell Folders'
    $value = (Get-ItemProperty -Path $key).'{374DE290-123F-4565-9164-39C4925E467B}'
    if ($value) { $downloads = [Environment]::ExpandEnvironmentVariables($value) }
} catch {}
New-Item -ItemType Directory -Path $downloads -Force | Out-Null
$stamp = Get-Date -Format 'yyyyMMdd-HHmmss'
$work = Join-Path $env:TEMP ("CodeTrace-V8-" + [guid]::NewGuid())
$report = Join-Path $work 'informe'
New-Item -ItemType Directory -Path $report -Force | Out-Null
$utf8 = New-Object System.Text.UTF8Encoding($false)
$dotnet = (Get-Command dotnet.exe).Source
$sdk = & $dotnet --list-sdks | ForEach-Object {
    if ($_ -match '^(10\.0\.\d+)\s') { $Matches[1] }
} | Sort-Object { [version]$_ } -Descending | Select-Object -First 1
if (!$sdk) { throw 'SDK .NET 10 no encontrado.' }

function Get-Cases([string]$url, [string]$name) {
    $path = Join-Path $work $name
    Invoke-WebRequest -Uri $url -UseBasicParsing -OutFile $path
    $parsed = ConvertFrom-Json -InputObject ([IO.File]::ReadAllText($path, $utf8))
    foreach ($item in $parsed) { $item }
}
$oldUrl = 'https://raw.githubusercontent.com/marcos-moreira-dev/CodeTrace/66d6ac161edc6677024d0c8110634bfe0ed75900/audit/csharp14-v7/cases.json'
$newUrl = 'https://raw.githubusercontent.com/marcos-moreira-dev/CodeTrace/76df4905361a0f5d76e37d602c4e144a43050f70/audit/csharp14-v8/cases-new.json'
$old = @(Get-Cases $oldUrl 'old.json')
$new = @(Get-Cases $newUrl 'new.json')
if ($old.Count -ne 206 -or $new.Count -ne 12) { throw 'Inventario inesperado.' }
$retry = @($old | Where-Object { $_.archivo -match '/(06-cortocircuito|01-try-catch|05-raiz-validada|04-constructores-sobrecargados)/Program\.cs$' })
if ($retry.Count -ne 4) { throw 'Casos de regresion no encontrados.' }
$cases = @($retry + $new)
[IO.File]::WriteAllText((Join-Path $work 'global.json'), ('{"sdk":{"version":"' + $sdk + '","rollForward":"disable"}}'), $utf8)
[IO.File]::WriteAllText((Join-Path $work 'NuGet.Config'), '<configuration><packageSources><clear /></packageSources></configuration>', $utf8)
$xml = '<Project Sdk="Microsoft.NET.Sdk"><PropertyGroup><OutputType>Exe</OutputType><TargetFramework>net10.0</TargetFramework><LangVersion>14.0</LangVersion><ImplicitUsings>enable</ImplicitUsings><Nullable>enable</Nullable></PropertyGroup></Project>'
$bootstrap = @'
using System;
using System.IO;
using System.Text;
using System.Runtime.CompilerServices;

internal static class AuditUtf8
{
    [ModuleInitializer]
    internal static void Initialize()
    {
        var utf8 = new UTF8Encoding(false);
        Console.SetOut(new StreamWriter(Console.OpenStandardOutput(), utf8) { AutoFlush = true });
        Console.SetError(new StreamWriter(Console.OpenStandardError(), utf8) { AutoFlush = true });
        Console.SetIn(new StreamReader(Console.OpenStandardInput(), utf8));
    }
}
'@

function Run-Dotnet([string]$arguments, [string]$dir, [string]$inputText, [int]$timeout) {
    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $dotnet
    $psi.Arguments = $arguments
    $psi.WorkingDirectory = $dir
    $psi.UseShellExecute = $false
    $psi.CreateNoWindow = $true
    $psi.RedirectStandardOutput = $true
    $psi.RedirectStandardError = $true
    $psi.RedirectStandardInput = $true
    $psi.StandardOutputEncoding = $utf8
    $psi.StandardErrorEncoding = $utf8
    $psi.EnvironmentVariables['DOTNET_NOLOGO'] = '1'
    $psi.EnvironmentVariables['DOTNET_CLI_TELEMETRY_OPTOUT'] = '1'
    $psi.EnvironmentVariables['DOTNET_SYSTEM_GLOBALIZATION_INVARIANT'] = '1'
    $p = New-Object System.Diagnostics.Process
    $p.StartInfo = $psi
    try {
        [void]$p.Start()
        $stdout = $p.StandardOutput.ReadToEndAsync()
        $stderr = $p.StandardError.ReadToEndAsync()
        try {
            if ($inputText) { $p.StandardInput.Write($inputText) }
        } finally { $p.StandardInput.Close() }
        if (!$p.WaitForExit($timeout * 1000)) {
            $p.Kill()
            return @{ ExitCode = -1; StdOut = ''; StdErr = 'Timeout' }
        }
        if (!$stdout.Wait(5000) -or !$stderr.Wait(5000)) { throw 'Error al leer salida.' }
        return @{ ExitCode = $p.ExitCode; StdOut = $stdout.Result; StdErr = $stderr.Result }
    } finally { $p.Dispose() }
}
function Normalize([string]$s) {
    return ($s.Replace([string][char]13 + [char]10, [string][char]10)).TrimEnd([char]10)
}
function Clean([string]$s) {
    foreach ($path in @($work,$HOME,$env:TEMP)) {
        if ($path) { $s = [regex]::Replace($s,[regex]::Escape($path),'[ruta-local]','IgnoreCase') }
    }
    return $s
}

$results = New-Object 'System.Collections.Generic.List[object]'
$i = 0
Write-Host "SDK $sdk - $($cases.Count) casos (4 regresiones + 12 nuevos)" -ForegroundColor Cyan
foreach ($case in $cases) {
    $i++
    $dir = Join-Path $work "caso-$i"
    New-Item -ItemType Directory -Path $dir | Out-Null
    $row = [ordered]@{ Numero=$i; Archivo=$case.archivo; Estado='PENDIENTE'; Entrada=$case.entrada; Esperado=$case.salida; Obtenido=''; Compilacion=$null; Ejecucion=$null; Detalle='' }
    try {
        [IO.File]::WriteAllText((Join-Path $dir 'Program.cs'),[string]$case.codigo,$utf8)
        [IO.File]::WriteAllText((Join-Path $dir 'Practice.csproj'),$xml,$utf8)
        [IO.File]::WriteAllText((Join-Path $dir 'AuditUtf8.cs'),$bootstrap,$utf8)
        $b = Run-Dotnet 'build Practice.csproj -c Release --nologo -v quiet -p:NuGetAudit=false' $dir '' 180
        $b.StdOut = Clean $b.StdOut
        $b.StdErr = Clean $b.StdErr
        $row.Compilacion = $b
        if ($b.ExitCode -ne 0) {
            $row.Estado = 'ERROR_COMPILACION'
        } else {
            $r = Run-Dotnet 'bin\Release\net10.0\Practice.dll' $dir ([string]$case.entrada) 20
            $actual = Normalize $r.StdOut
            $row.Obtenido = Clean $actual
            $r.StdOut = Clean $r.StdOut
            $r.StdErr = Clean $r.StdErr
            $row.Ejecucion = $r
            if ($r.ExitCode -ne 0) { $row.Estado = 'ERROR_EJECUCION' }
            elseif ($r.StdErr) { $row.Estado = 'STDERR_INESPERADO' }
            elseif ($actual -cne (Normalize $case.salida)) { $row.Estado = 'SALIDA_DISTINTA' }
            else { $row.Estado = 'OK' }
        }
    } catch {
        $row.Estado = 'ERROR_VERIFICADOR'
        $row.Detalle = Clean $_.Exception.Message
    }
    $results.Add([pscustomobject]$row)
    $color = if ($row.Estado -eq 'OK') { 'Green' } else { 'Red' }
    Write-Host "[$i/$($cases.Count)] $($row.Estado) - $($case.archivo)" -ForegroundColor $color
}

$data = @{ Biblioteca='CodeTrace V8'; SDK=$sdk; Framework='net10.0'; Lenguaje='C# 14'; Alcance='4 regresiones V7 y 12 incorporaciones V8'; Captura='UTF-8 explicit streams'; Globalizacion='Invariant'; Total=$cases.Count; Fecha=(Get-Date).ToString('o'); Resultados=$results.ToArray(); FuenteV7='66d6ac161edc6677024d0c8110634bfe0ed75900'; FuenteV8='76df4905361a0f5d76e37d602c4e144a43050f70' }
[IO.File]::WriteAllText((Join-Path $report 'resultados.json'),(ConvertTo-Json -InputObject $data -Depth 12),$utf8)
$summary = $results | Group-Object Estado | Select-Object Name,Count
$summary | Format-Table -AutoSize | Out-String | Set-Content (Join-Path $report 'resumen.txt') -Encoding UTF8
$results | Select-Object Numero,Archivo,Estado | Export-Csv (Join-Path $report 'inventario.csv') -NoTypeInformation -Encoding UTF8
$destination = Join-Path $downloads "CodeTrace-CSharp14-V8-Retroalimentacion-$stamp.zip"
Compress-Archive -Path (Join-Path $report '*') -DestinationPath $destination -Force
$summary | Format-Table -AutoSize
Write-Host "ZIP: $destination" -ForegroundColor Green
Invoke-Item $downloads
