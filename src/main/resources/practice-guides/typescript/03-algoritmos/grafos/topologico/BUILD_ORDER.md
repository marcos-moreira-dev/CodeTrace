# topologico — TypeScript

Kahn usa grados de entrada y detecta ciclos por cantidad de vértices procesados.

Archivos: `kahn.ts`.

## Bottom-up

Construye grados → cola de fuentes → elimina dependencias → comprueba ciclo → cliente.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Dibuja una tarea con dos requisitos y explica cuándo se libera.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
