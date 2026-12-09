# Hash encadenado — C# 12 / .NET 8

## Concepto

Cubetas con KeyValuePair; se compara la clave real. Buscar devuelve bool y un parámetro out, sin usar centinela para ausencia. Dos claves con dos cubetas no garantizan colisión.

## Bottom-up

1. `TablaHash.cs` — TablaHash<T>, Indice, Poner y Buscar.
2. `MainTablaHash.cs` — Insertar A,B, actualizar A y comprobar ausencia de Z.

## Top-down

1. `MainTablaHash.cs` — Bosquejar el uso y resultado: Insertar A,B, actualizar A y comprobar ausencia de Z.
2. `TablaHash.cs` — TablaHash<T>, Indice, Poner y Buscar.
3. `MainTablaHash.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'TablaHash.cs', 'MainTablaHash.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
A=3, B=2
```

Esta guía se consulta, no se mecanografía.
