# heap — TypeScript

MinHeap representa un árbol completo en un arreglo.

Archivos: `MainHeap.ts`, `MinHeap.ts`.

## Bottom-up

Intercambio → inserción ascendente → extracción descendente → cliente.

## Top-down

Bosqueja `MainHeap.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `MinHeap.ts`. Completa el cliente al final.

## Híbrido y comprobación

El padre no supera sus hijos; el arreglo no tiene que estar ordenado.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
