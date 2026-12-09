# Hash abierto — C# 12 / .NET 8

## Concepto

Sondeo lineal sobre dos arreglos de claves y valores. No hay borrado ni redimensionamiento. GetHashCode de cadenas no garantiza la misma distribución en cada proceso; el cliente comprueba saturación, no una colisión fija.

## Bottom-up

1. `HashAbierto.cs` — HashAbierto, Indice, Poner, Buscar y Cantidad.
2. `MainHashAbierto.cs` — Insertar A,B, actualizar A, buscar Z y rechazar C por tabla llena.

## Top-down

1. `MainHashAbierto.cs` — Bosquejar el uso y resultado: Insertar A,B, actualizar A, buscar Z y rechazar C por tabla llena.
2. `HashAbierto.cs` — HashAbierto, Indice, Poner, Buscar y Cantidad.
3. `MainHashAbierto.cs` — Completar el cliente y verificar.

## Híbrido

1. Reconstruir un contrato y operación mínimos.
2. Completar los colaboradores en una copia y verificar casos pequeños.
3. Completar el cliente original y comprobar sus resultados.

## Comprobación

Con el SDK .NET 8, desde PowerShell en una copia de esta unidad, crea un proyecto temporal nuevo. No mezcles otros ejercicios, pues pueden tener otros puntos de entrada o clases con los mismos nombres.

```powershell
$dest = Join-Path $env:TEMP ("ct-cs-" + [guid]::NewGuid().ToString("N"))
dotnet new console -f net8.0 -o $dest
Remove-Item (Join-Path $dest "Program.cs")
Copy-Item -LiteralPath 'HashAbierto.cs', 'MainHashAbierto.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Tabla llena controlada
```

Esta guía se consulta, no se mecanografía.
