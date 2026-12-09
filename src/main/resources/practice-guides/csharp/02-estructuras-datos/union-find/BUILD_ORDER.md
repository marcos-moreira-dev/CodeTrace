# Union-Find — C# 12 / .NET 8

## Concepto

Compresión de caminos y unión por tamaño mantienen representantes y número de componentes. No guarda rutas de un grafo; presupone índices válidos.

## Bottom-up

1. `UnionFind.cs` — UnionFind, Raiz, Unir, Conectados y Componentes.
2. `MainUnionFind.cs` — Unir 0-1 y 1-2 de cinco elementos; repetir 0-2 y comprobar tres componentes.

## Top-down

1. `MainUnionFind.cs` — Bosquejar el uso y resultado: Unir 0-1 y 1-2 de cinco elementos; repetir 0-2 y comprobar tres componentes.
2. `UnionFind.cs` — UnionFind, Raiz, Unir, Conectados y Componentes.
3. `MainUnionFind.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'UnionFind.cs', 'MainUnionFind.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Componentes: 3
```

Esta guía se consulta, no se mecanografía.
