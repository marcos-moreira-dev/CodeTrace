# composite — TypeScript

ArchivoMapa cuenta uno; CarpetaMapa suma el resultado de hijos.

Archivos: `MainRecursos.ts`, `Recursos.ts`.

## Bottom-up

Recurso → ArchivoMapa → CarpetaMapa → MainRecursos.

## Top-down

Bosqueja `MainRecursos.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Recursos.ts`. Completa el cliente al final.

## Híbrido y comprobación

Calcula tres recursos en el árbol del cliente.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
