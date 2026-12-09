# Composite — C# 12 / .NET 8

## Concepto

IElemento permite sumar tamaños de hojas y carpetas recursivamente. Solo se rechaza el ciclo directo; se presupone un árbol acíclico en memoria.

## Bottom-up

1. `Elementos.cs` — IElemento, Archivo, Carpeta, Agregar y Bytes.
2. `MainComposite.cs` — Construir proyecto/src con tamaños 120,80,20.

## Top-down

1. `MainComposite.cs` — Bosquejar el uso y resultado: Construir proyecto/src con tamaños 120,80,20.
2. `Elementos.cs` — IElemento, Archivo, Carpeta, Agregar y Bytes.
3. `MainComposite.cs` — Completar el cliente y verificar.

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
Copy-Item -LiteralPath 'Elementos.cs', 'MainComposite.cs' -Destination $dest
dotnet build $dest
dotnet run --project $dest --no-build
```

Quitar Program.cs elimina el punto de entrada generado por la plantilla. Compilar requiere todos los colaboradores aunque el orden de escritura elegido sea distinto. Si un comando falla, no continúes hasta resolverlo. El código de referencia no se modifica.

Resultado esperado:

```text
Bytes: 220
```

Esta guía se consulta, no se mecanografía.
