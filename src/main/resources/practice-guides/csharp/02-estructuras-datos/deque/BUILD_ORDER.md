# Deque — C# 12 / .NET 8

## Concepto

Las cuatro operaciones de extremo se apoyan en LinkedList<T> de .NET, no en nodos propios.

## Bottom-up

1. `DequeCurso.cs` — DequeCurso<T>, AgregarPrimero, AgregarUltimo, QuitarPrimero y QuitarUltimo.
2. `MainDeque.cs` — Insertar B, A al inicio y C al final; retirar A,C,B.

## Top-down

1. `MainDeque.cs` — Bosquejar el uso y resultado: Insertar B, A al inicio y C al final; retirar A,C,B.
2. `DequeCurso.cs` — DequeCurso<T>, AgregarPrimero, AgregarUltimo, QuitarPrimero y QuitarUltimo.
3. `MainDeque.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'DequeCurso.cs', 'MainDeque.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Deque comprobado
```

Esta guía se consulta, no se mecanografía.
