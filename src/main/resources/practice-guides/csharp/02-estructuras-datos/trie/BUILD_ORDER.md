# Trie — C# 12 / .NET 8

## Concepto

Dictionary<char,Nodo> comparte prefijos por unidades UTF-16; Fin distingue palabras completas.

## Bottom-up

1. `Trie.cs` — Nodo, Trie, Insertar, BuscarNodo, Contiene y Prefijo.
2. `MainTrie.cs` — Insertar casa y casco y comprobar cas como prefijo pero no palabra.

## Top-down

1. `MainTrie.cs` — Bosquejar el uso y resultado: Insertar casa y casco y comprobar cas como prefijo pero no palabra.
2. `Trie.cs` — Nodo, Trie, Insertar, BuscarNodo, Contiene y Prefijo.
3. `MainTrie.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Trie.cs', 'MainTrie.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Trie de prefijos correcto
```

Esta guía se consulta, no se mecanografía.
