# mochila-01 — TypeScript

Cada artículo se utiliza como máximo una vez; DP representa el mejor resultado alcanzable.

Archivos: `mochila_01.ts`.

## Bottom-up

Inicializa tabla → recorre artículos → actualiza capacidades → resultado.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Explica por qué el sentido del recorrido de capacidad importa.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
