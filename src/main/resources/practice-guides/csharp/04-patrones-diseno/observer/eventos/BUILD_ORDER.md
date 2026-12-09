# Observer mediante eventos — C# 12 / .NET 8

## Concepto

EventHandler<PedidoEventArgs> expresa una notificación tipada. += suscribe y -= desuscribe; solo el emisor puede invocar el evento. No se persiste un pedido real.

## Bottom-up

1. `EmisorPedidos.cs` — PedidoEventArgs, EmisorPedidos, Despachado y Despachar.
2. `MainObserver.cs` — Suscribir, despachar A-001, desuscribir y despachar B-002.

## Top-down

1. `MainObserver.cs` — Bosquejar el uso y resultado: Suscribir, despachar A-001, desuscribir y despachar B-002.
2. `EmisorPedidos.cs` — PedidoEventArgs, EmisorPedidos, Despachado y Despachar.
3. `MainObserver.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'EmisorPedidos.cs', 'MainObserver.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Pedido A-001
```

Esta guía se consulta, no se mecanografía.
