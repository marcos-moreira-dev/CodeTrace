# Funciones, genéricos y asincronía — TypeScript 5.9

## Concepto

Los tres archivos son autónomos: no se importan mutuamente. Receptor expresa la firma de un callback, no una instancia de clase. El orden siguiente es de estudio, no una dependencia.

## Bottom-up

1. `genericos.ts`: definir primero<T>, preparar datos y observar T | undefined.
2. `callbacks.ts`: declarar Receptor, definir notificar y mostrar, y llamar con función y lambda.
3. `async.ts`: definir consultar, iniciar con await e invocar iniciar.

## Top-down

1. En `genericos.ts`, bosquejar las llamadas con números y cadenas; deducir la firma y completar primero.
2. En `callbacks.ts`, bosquejar las dos notificaciones; deducir Receptor y completar las funciones.
3. En `async.ts`, bosquejar el consumo con await y después implementar consultar e iniciar.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist genericos.ts callbacks.ts async.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
genericos.js: 4 uno
callbacks.js: Hola y Lista (dos líneas)
async.js: 21
```

## Reto

Ejecutar cada archivo por separado. Distinguir pasar una función de invocarla.

## Diagrama explicativo

![Flujo conceptual](callback.svg)
