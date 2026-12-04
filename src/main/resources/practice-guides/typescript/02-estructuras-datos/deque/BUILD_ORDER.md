# deque — TypeScript

Cada nodo contiene anterior y siguiente; se inserta y extrae por los dos extremos.

Archivos: `DequeEnlazado.ts`, `MainDeque.ts`.

## Bottom-up

Nodo → insertarPrimero/Ultimo → quitarPrimero/Ultimo → cliente.

## Top-down

Bosqueja `MainDeque.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `DequeEnlazado.ts`. Completa el cliente al final.

## Híbrido y comprobación

Inserta B, A al inicio, C al final; retira A,C,B.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
