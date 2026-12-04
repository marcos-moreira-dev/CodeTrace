# funciones — TypeScript

async.ts, callbacks.ts y genericos.ts son ejemplos independientes; no se importan mutuamente. Receptor es una firma de función.

Archivos: `async.ts`, `callbacks.ts`, `genericos.ts`.

## Bottom-up

Empieza por genericos.ts (T y readonly); después callbacks.ts (función como argumento), y async.ts (Promise y await).

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Predice 4 y uno; luego Hola y Lista; finalmente 21. No confundas pasar una función con invocarla.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.

## Diagrama explicativo

![Flujo conceptual](callback.svg)
