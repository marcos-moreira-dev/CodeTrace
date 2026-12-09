# Grafo ponderado — C# 12 / .NET 8

## Concepto

Diccionario de listas de Arista. Las aristas son dirigidas, admiten pesos finitos y pueden repetirse; Vecinos devuelve una vista de solo lectura de la lista, no una copia. No hay algoritmo de rutas.

## Bottom-up

1. `GrafoPonderado.cs` — Record Arista, GrafoPonderado, Conectar y Vecinos.
2. `MainGrafoPonderado.cs` — Conectar GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; verificar CUE sin salidas.

## Top-down

1. `MainGrafoPonderado.cs` — Bosquejar el uso y resultado: Conectar GYE→UIO 12, GYE→CUE 18 y UIO→CUE 8; verificar CUE sin salidas.
2. `GrafoPonderado.cs` — Record Arista, GrafoPonderado, Conectar y Vecinos.
3. `MainGrafoPonderado.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'GrafoPonderado.cs', 'MainGrafoPonderado.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Arcos desde GYE: 2
```

Esta guía se consulta, no se mecanografía.
