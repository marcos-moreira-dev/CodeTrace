# merge-sort — TypeScript

Divide el problema, ordena las partes y mezcla.

Archivos: `merge_sort.ts`.

## Bottom-up

Implementa caso base y división; después la mezcla y la prueba de ejemplo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Traza [4,1,3,2] hasta subarreglos de un elemento.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
