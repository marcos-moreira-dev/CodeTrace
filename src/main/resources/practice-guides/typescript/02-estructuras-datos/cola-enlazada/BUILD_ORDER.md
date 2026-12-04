# cola-enlazada — TypeScript

Nodo<T> enlaza siguiente; primero y ultimo deben quedar nulos al vaciar.

Archivos: `ColaEnlazada.ts`, `MainColaEnlazada.ts`.

## Bottom-up

Nodo → extremos → encolar → desencolar → cliente.

## Top-down

Bosqueja `MainColaEnlazada.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `ColaEnlazada.ts`. Completa el cliente al final.

## Híbrido y comprobación

A,B salen FIFO; vuelve a insertar C después de vaciar.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
