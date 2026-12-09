# Cola enlazada — C# 12 / .NET 8

## Concepto

Nodos con cabeza y cola permiten FIFO en tiempo constante. Al quedar vacía, ambos extremos vuelven a null.

## Bottom-up

1. `ColaEnlazada.cs` — Nodo, ColaEnlazada<T>, Encolar, Desencolar y Cantidad.
2. `MainColaEnlazada.cs` — Encolar A,B, vaciar y reutilizar con C.

## Top-down

1. `MainColaEnlazada.cs` — Bosquejar el uso y resultado: Encolar A,B, vaciar y reutilizar con C.
2. `ColaEnlazada.cs` — Nodo, ColaEnlazada<T>, Encolar, Desencolar y Cantidad.
3. `MainColaEnlazada.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'ColaEnlazada.cs', 'MainColaEnlazada.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
FIFO enlazada verificada
```

Esta guía se consulta, no se mecanografía.
