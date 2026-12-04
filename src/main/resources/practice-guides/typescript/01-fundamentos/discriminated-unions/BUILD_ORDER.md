# discriminated-unions — TypeScript

Estado es una unión discriminada por tipo; switch y never comprueban exhaustividad.

Archivos: `discriminated_unions.ts`.

## Bottom-up

Define las variantes; escribe describir y cada caso; deja never para detectar una variante omitida; ejecuta el ejemplo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Agrega una variante en una copia y observa el error de exhaustividad.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.

## Diagrama explicativo

![Flujo conceptual](narrowing.svg)
