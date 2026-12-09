# Cola circular — C# 12 / .NET 8

## Concepto

FIFO de capacidad fija con inicio, siguiente y Cantidad; ambos índices avanzan módulo capacidad y la celda se limpia al extraer.

## Bottom-up

1. `ColaCircular.cs` — ColaCircular<T>, Encolar y Desencolar.
2. `MainColaCircular.cs` — Llenar 10,20,30, retirar 10, insertar 40 y vaciar.

## Top-down

1. `MainColaCircular.cs` — Bosquejar el uso y resultado: Llenar 10,20,30, retirar 10, insertar 40 y vaciar.
2. `ColaCircular.cs` — ColaCircular<T>, Encolar y Desencolar.
3. `MainColaCircular.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'ColaCircular.cs', 'MainColaCircular.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Cola circular: prueba de wrap-around OK
```

Esta guía se consulta, no se mecanografía.
