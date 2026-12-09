# Strategy — C# 12 / .NET 8

## Concepto

ITarifa define un cálculo decimal; Facturador delega a la implementación y valida subtotal no negativo. No es un cálculo tributario completo.

## Bottom-up

1. `Tarifas.cs` — ITarifa, TarifaNormal, TarifaFidelidad y Facturador.
2. `MainStrategy.cs` — Comparar políticas sobre 100.

## Top-down

1. `MainStrategy.cs` — Bosquejar el uso y resultado: Comparar políticas sobre 100.
2. `Tarifas.cs` — ITarifa, TarifaNormal, TarifaFidelidad y Facturador.
3. `MainStrategy.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Tarifas.cs', 'MainStrategy.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

Normal=100; fidelidad=90.00 (el separador decimal depende de la cultura).

Esta guía se consulta, no se mecanografía.
