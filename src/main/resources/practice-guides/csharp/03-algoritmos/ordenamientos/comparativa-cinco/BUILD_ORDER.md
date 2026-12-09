# Cinco ordenamientos — C# 12 / .NET 8

## Concepto

Cinco algoritmos modifican int[] in-place. El cliente usa Action<int[]> y verifica resultados, no tiempo o estabilidad.

## Bottom-up

1. `Ordenadores.cs` — Ordenadores.Insercion, Burbuja, Mezcla, Heap y Rapido.
2. `MainOrdenamientos.cs` — Aplicar cada método a una copia de la entrada, un arreglo vacío y repetidos.

## Top-down

1. `MainOrdenamientos.cs` — Bosquejar el uso y resultado: Aplicar cada método a una copia de la entrada, un arreglo vacío y repetidos.
2. `Ordenadores.cs` — Ordenadores.Insercion, Burbuja, Mezcla, Heap y Rapido.
3. `MainOrdenamientos.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Ordenadores.cs', 'MainOrdenamientos.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

Cada método imprime [1, 2, 3, 5, 7, 8, 9], precedido por su nombre.

Esta guía se consulta, no se mecanografía.
