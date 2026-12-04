# circular — TypeScript

La última referencia cierra el ciclo; no se recorre hasta null.

Archivos: `ListaCircular.ts`, `MainListaCircular.ts`.

## Bottom-up

Nodo → inserción vacía/no vacía → recorrido limitado → cliente.

## Top-down

Bosqueja `MainListaCircular.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `ListaCircular.ts`. Completa el cliente al final.

## Híbrido y comprobación

Dibuja los enlaces antes y después de rotar si la operación está disponible.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
