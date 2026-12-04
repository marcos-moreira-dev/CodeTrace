# factory — TypeScript

crearAviso devuelve MensajeSala; MensajeChat queda oculto al consumidor.

Archivos: `Chat.ts`, `MainChat.ts`.

## Bottom-up

Contrato → clase interna → función de fábrica → MainChat.

## Top-down

Bosqueja `MainChat.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Chat.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia el texto del mensaje.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
