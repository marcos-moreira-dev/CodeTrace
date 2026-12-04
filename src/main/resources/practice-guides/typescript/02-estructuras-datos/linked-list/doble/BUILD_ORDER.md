# doble — TypeScript

Cada nodo tiene anterior y siguiente; actualiza ambos extremos.

Archivos: `ListaDoble.ts`, `MainListaDoble.ts`.

## Bottom-up

Nodo → inserciones → recorrido/operaciones disponibles → cliente.

## Top-down

Bosqueja `MainListaDoble.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `ListaDoble.ts`. Completa el cliente al final.

## Híbrido y comprobación

Dibuja los enlaces de tres elementos y comprueba los extremos.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
