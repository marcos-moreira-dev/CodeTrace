# busqueda-binaria — TypeScript

busquedaBinaria requiere entrada ordenada y devuelve -1 si no encuentra el objetivo; es un módulo exportado.

Archivos: `busqueda_binaria.ts`.

## Bottom-up

Escribe límites, punto medio y actualización del intervalo; prueba desde un cliente temporal.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Busca 7 en [1,3,7,9] y busca 2.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
