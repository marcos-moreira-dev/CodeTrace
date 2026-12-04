# notificaciones — TypeScript

Las funciones u objetos envoltorio conservan el contrato de notificación.

Archivos: `decorator_notificaciones.ts`, `MainDecorator.ts`.

## Bottom-up

Define notificador base → un decorador → otro → cliente.

## Top-down

Bosqueja `MainDecorator.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `decorator_notificaciones.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia el orden de envolturas y observa el resultado.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
