# doble-circular — TypeScript

El primero y el último se enlazan en los dos sentidos.

Archivos: `ListaDobleCircular.ts`, `MainListaDobleCircular.ts`.

## Bottom-up

Nodo → primer nodo → inserción en círculo → recorridos → cliente.

## Top-down

Bosqueja `MainListaDobleCircular.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `ListaDobleCircular.ts`. Completa el cliente al final.

## Híbrido y comprobación

Recorre tres nodos en ambos sentidos sin repetir indefinidamente.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
