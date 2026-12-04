# pila — TypeScript

La pila devuelve primero el último elemento insertado.

Archivos: `MainPila.ts`, `pila.ts`.

## Bottom-up

Implementa almacenamiento, apilar y desapilar; después MainPila.

## Top-down

Bosqueja `MainPila.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `pila.ts`. Completa el cliente al final.

## Híbrido y comprobación

Traza tres inserciones y dos extracciones.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
