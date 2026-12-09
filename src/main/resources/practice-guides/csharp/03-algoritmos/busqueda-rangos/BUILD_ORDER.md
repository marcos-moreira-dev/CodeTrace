# Búsqueda de rangos — C# 12 / .NET 8

## Concepto

Lower encuentra primer valor >= objetivo y Upper primero > objetivo en un arreglo ascendente. Ambos devuelven posiciones en [0,n].

## Bottom-up

1. `LimitesOrdenados.cs` — LimitesOrdenados.Lower y Upper.
2. `MainLimitesOrdenados.cs` — Buscar 3 y 4 en [1,3,3,3,5,9].

## Top-down

1. `MainLimitesOrdenados.cs` — Bosquejar el uso y resultado: Buscar 3 y 4 en [1,3,3,3,5,9].
2. `LimitesOrdenados.cs` — LimitesOrdenados.Lower y Upper.
3. `MainLimitesOrdenados.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'LimitesOrdenados.cs', 'MainLimitesOrdenados.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

Esta guía se consulta, no se mecanografía.
