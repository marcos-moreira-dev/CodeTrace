# Decorator — C# 12 / .NET 8

## Concepto

ConPrefijo conserva INotificador y delega al objeto interno. No cambia el contrato como Adapter.

## Bottom-up

1. `Notificadores.cs` — INotificador, NotificadorConsola y ConPrefijo.
2. `MainDecorator.cs` — Enviar Pedido confirmado con prefijo [INFO].

## Top-down

1. `MainDecorator.cs` — Bosquejar el uso y resultado: Enviar Pedido confirmado con prefijo [INFO].
2. `Notificadores.cs` — INotificador, NotificadorConsola y ConPrefijo.
3. `MainDecorator.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Notificadores.cs', 'MainDecorator.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
[INFO] Pedido confirmado
```

Esta guía se consulta, no se mecanografía.
