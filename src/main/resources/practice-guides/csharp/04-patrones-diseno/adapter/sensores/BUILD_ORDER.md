# Adapter — C# 12 / .NET 8

## Concepto

El dominio consume ISensorCelsius; el proveedor externo ofrece Fahrenheit. La adaptación se realiza por composición.

## Bottom-up

1. `Sensores.cs` — ISensorCelsius, SensorExterno y AdaptadorSensor.
2. `MainAdapter.cs` — Convertir 77 Fahrenheit y comprobar 25 Celsius.

## Top-down

1. `MainAdapter.cs` — Bosquejar el uso y resultado: Convertir 77 Fahrenheit y comprobar 25 Celsius.
2. `Sensores.cs` — ISensorCelsius, SensorExterno y AdaptadorSensor.
3. `MainAdapter.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Sensores.cs', 'MainAdapter.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Temperatura: 25 °C
```

Esta guía se consulta, no se mecanografía.
