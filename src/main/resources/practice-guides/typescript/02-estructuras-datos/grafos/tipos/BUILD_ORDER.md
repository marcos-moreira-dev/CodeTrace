# tipos — TypeScript

Orientacion y ponderado describen propiedades independientes; Grafo ofrece operaciones y consultas estructurales.

Archivos: `Grafo.ts`, `MainTiposGrafo.ts`.

## Bottom-up

Tipos → vértices y conectar → contadores → consultas de estructura → cliente por etapas.

## Top-down

Bosqueja `MainTiposGrafo.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Grafo.ts`. Completa el cliente al final.

## Híbrido y comprobación

Distingue grafo dirigido de no dirigido y verifica las condiciones de las consultas.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
