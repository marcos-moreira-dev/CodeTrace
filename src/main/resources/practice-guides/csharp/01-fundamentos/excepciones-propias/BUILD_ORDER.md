# Excepción de inventario — C# 12 / .NET 8

## Concepto

El modelo conserva stock no negativo; una excepción propia transporta Disponible y un mensaje. El cliente usa un filtro catch when. C# no impone excepciones checked.

## Bottom-up

1. `Inventario.cs` — StockInsuficienteException, Inventario, Despachar y Disponible.
2. `MainExcepciones.cs` — Despachar 2 de 5 y rechazar 8; comprobar que quedan 3.

## Top-down

1. `MainExcepciones.cs` — Bosquejar el uso y resultado: Despachar 2 de 5 y rechazar 8; comprobar que quedan 3.
2. `Inventario.cs` — StockInsuficienteException, Inventario, Despachar y Disponible.
3. `MainExcepciones.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Inventario.cs', 'MainExcepciones.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Rechazo: Pedido 8, disponible 3
```

Esta guía se consulta, no se mecanografía.
