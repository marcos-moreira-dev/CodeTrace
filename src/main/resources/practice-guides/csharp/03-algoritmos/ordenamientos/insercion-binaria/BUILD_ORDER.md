# Inserción binaria — C# 12 / .NET 8

## Concepto

Buscar el límite superior en el prefijo reduce comparaciones, pero no desplazamientos cuadráticos en peor caso. Insertar después de iguales preserva estabilidad.

## Bottom-up

1. `InsercionBinaria.cs` — InsercionBinaria.Ordenar.
2. `MainInsercionBinaria.cs` — Ordenar 5,1,3,3,2 y probar entrada vacía.

## Top-down

1. `MainInsercionBinaria.cs` — Bosquejar el uso y resultado: Ordenar 5,1,3,3,2 y probar entrada vacía.
2. `InsercionBinaria.cs` — InsercionBinaria.Ordenar.
3. `MainInsercionBinaria.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'InsercionBinaria.cs', 'MainInsercionBinaria.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

Esta guía se consulta, no se mecanografía.
