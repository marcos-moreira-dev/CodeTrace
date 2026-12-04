# adapter — TypeScript

Ping.ts contiene proveedor en microsegundos y adaptador a milisegundos.

Archivos: `MainPing.ts`, `Ping.ts`.

## Bottom-up

Proveedor → VistaPing → AdaptadorPing → MainPing.

## Top-down

Bosqueja `MainPing.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Ping.ts`. Completa el cliente al final.

## Híbrido y comprobación

42000 microsegundos se muestran como 42 ms.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
