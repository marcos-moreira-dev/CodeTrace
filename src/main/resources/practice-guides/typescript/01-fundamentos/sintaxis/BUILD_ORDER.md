# sintaxis — TypeScript

variables.ts y control.ts son ejemplos independientes.

Archivos: `control.ts`, `variables.ts`.

## Bottom-up

variables.ts: const/let, tipos, actualización y salida. control.ts: acumulador, bucle, condición y retorno.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Predice CodeTrace, 5, true y sumarPares(10)=30.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
