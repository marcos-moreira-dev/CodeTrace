# Representación de grafos — C# 12 / .NET 8

## Concepto

Diccionario de diccionarios con peso único por pareja dirigida; rechaza lazos y pesos no finitos. Vecinos devuelve una copia. A diferencia del modelo con listas, repetir una pareja sustituye el peso.

## Bottom-up

1. `Grafo.cs` — Grafo, Vertice, Conectar y Vecinos.
2. `MainGrafo.cs` — Construir la red de tres vértices; comprobar dos adyacencias desde GYE y cero desde CUE.

## Top-down

1. `MainGrafo.cs` — Bosquejar el uso y resultado: Construir la red de tres vértices; comprobar dos adyacencias desde GYE y cero desde CUE.
2. `Grafo.cs` — Grafo, Vertice, Conectar y Vecinos.
3. `MainGrafo.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Grafo.cs', 'MainGrafo.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Adyacencias GYE: 2
```

Esta guía se consulta, no se mecanografía.
