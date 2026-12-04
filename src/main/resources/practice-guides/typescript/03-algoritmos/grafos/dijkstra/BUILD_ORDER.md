# dijkstra — TypeScript

La variante cuadrática usa Map por vértice y Set para visitados; valida todos los pesos.

Archivos: `cuadratico.ts`.

## Bottom-up

Normaliza los vértices → inicializa distancias → elige mínimo → relaja → ejecuta la red de ejemplo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

A→E cuesta 7; explica por qué no necesita una cola de prioridad.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
