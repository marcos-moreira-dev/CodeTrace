# Observer con interfaces — C# 12 / .NET 8

## Concepto

El centro mantiene observadores IObservador y llama Actualizar de manera síncrona. No implementa desuscripción ni eventos del lenguaje.

## Bottom-up

1. `Observador.cs` — IObservador y ConsolaObservador.
2. `CentroEventos.cs` — CentroEventos, Registrar y Publicar.
3. `Demo.cs` — Registrar ConsolaObservador y publicar Factura 001.

## Top-down

1. `Demo.cs` — Bosquejar el uso y resultado: Registrar ConsolaObservador y publicar Factura 001.
2. `CentroEventos.cs` — CentroEventos, Registrar y Publicar.
3. `Observador.cs` — IObservador y ConsolaObservador.
4. `Demo.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Observador.cs', 'CentroEventos.cs', 'Demo.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Factura 001
```

Esta guía se consulta, no se mecanografía.
