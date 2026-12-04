# basico — TypeScript

observador.ts implementa una variante mínima independiente de BusEventos.

Archivos: `MainObserverBasico.ts`, `observador.ts`.

## Bottom-up

Define contrato de oyente → registro → notificación → cliente.

## Top-down

Bosqueja `MainObserverBasico.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `observador.ts`. Completa el cliente al final.

## Híbrido y comprobación

Contrasta el sujeto con el evento publicado.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
