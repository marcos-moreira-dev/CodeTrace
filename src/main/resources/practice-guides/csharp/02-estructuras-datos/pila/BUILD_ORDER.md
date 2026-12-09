# Pila LIFO — C# 12 / .NET 8

## Concepto

Arreglo propio de capacidad inicial cuatro, que duplica al llenarse. Apilar cuesta O(1) amortizado; Desapilar limpia la celda. El cliente original no fuerza resize ni extracción vacía.

## Bottom-up

1. `Pila.cs` — Pila<T>, Apilar, Desapilar y Cantidad.
2. `MainPila.cs` — Apilar A,B,C, retirar C y B, comprobar cantidad 1.

## Top-down

1. `MainPila.cs` — Bosquejar el uso y resultado: Apilar A,B,C, retirar C y B, comprobar cantidad 1.
2. `Pila.cs` — Pila<T>, Apilar, Desapilar y Cantidad.
3. `MainPila.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Pila.cs', 'MainPila.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
LIFO verificado
```

Esta guía se consulta, no se mecanografía.
