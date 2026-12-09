# Variables y control — TypeScript 5.9

## Concepto

variables.ts y control.ts son ejemplos independientes. No hay dependencia ni un único cliente.

## Bottom-up

1. `variables.ts`: declarar const/let, actualizar archivos y mostrar el resultado.
2. `control.ts`: definir sumarPares, acumulador, bucle y condición; añadir la llamada.

## Top-down

1. En `variables.ts`, partir del resultado CodeTrace 5 true y deducir las declaraciones y actualización.
2. En `control.ts`, partir de sumarPares(10)=30 y deducir firma, acumulador, bucle y retorno.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist variables.ts control.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
variables.js: CodeTrace 5 true
control.js: 30
```

## Reto

Probar límite cero en una copia del segundo ejemplo.
