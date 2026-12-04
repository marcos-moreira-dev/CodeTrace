# observer — TypeScript

Evento.ts describe los datos; BusEventos.ts administra receptores.

Archivos: `BusEventos.ts`, `Evento.ts`, `MainObserver.ts`.

## Bottom-up

Evento.ts → BusEventos.ts → MainObserver.ts.

## Top-down

Bosqueja `MainObserver.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `BusEventos.ts`, `Evento.ts`. Completa el cliente al final.

## Híbrido y comprobación

Suscribe dos receptores y prueba la cancelación según la API.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
