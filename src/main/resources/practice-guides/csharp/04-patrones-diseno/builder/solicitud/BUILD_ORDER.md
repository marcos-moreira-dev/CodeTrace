# Builder — C# 12 / .NET 8

## Concepto

El builder recopila y valida datos; un record con propiedades init-only recibe una copia de las cabeceras. IReadOnlyList no garantiza inmutabilidad profunda. No realiza HTTP.

## Bottom-up

1. `Solicitud.cs` — Solicitud, SolicitudBuilder, Ruta, Metodo, Cabecera y Construir.
2. `MainBuilder.cs` — Construir POST /facturas con una cabecera.

## Top-down

1. `MainBuilder.cs` — Bosquejar el uso y resultado: Construir POST /facturas con una cabecera.
2. `Solicitud.cs` — Solicitud, SolicitudBuilder, Ruta, Metodo, Cabecera y Construir.
3. `MainBuilder.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Solicitud.cs', 'MainBuilder.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

Esta guía se consulta, no se mecanografía.
