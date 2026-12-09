# BST genérico — C# 12 / .NET 8

## Concepto

IComparable<T> establece el orden. Las claves iguales no se duplican; no hay balanceo automático ni método público de búsqueda.

## Bottom-up

1. `ArbolBST.cs` — Nodo, Insertar, InsertarEn e Inorden.
2. `MainArbolBST.cs` — Insertar 8,3,10,1,6,4,7 y comprobar orden.

## Top-down

1. `MainArbolBST.cs` — Bosquejar el uso y resultado: Insertar 8,3,10,1,6,4,7 y comprobar orden.
2. `ArbolBST.cs` — Nodo, Insertar, InsertarEn e Inorden.
3. `MainArbolBST.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'ArbolBST.cs', 'MainArbolBST.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
1, 3, 4, 6, 7, 8, 10
```

Esta guía se consulta, no se mecanografía.
