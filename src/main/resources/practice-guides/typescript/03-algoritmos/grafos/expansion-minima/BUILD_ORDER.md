# expansion-minima — TypeScript

Kruskal construye una expansión mínima con aristas ordenadas y conjuntos disjuntos.

Archivos: `kruskal.ts`.

## Bottom-up

Define datos de arista y estructura de conjuntos; ordena, une componentes y acumula; ejecuta el ejemplo.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Distingue costo total de expansión de un camino mínimo individual.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
