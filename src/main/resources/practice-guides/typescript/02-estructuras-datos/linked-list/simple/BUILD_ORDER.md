# simple — TypeScript

ListaSimple<T> solo inserta al inicio; el cliente no expone un recorrido.

Archivos: `lista_simple.ts`, `MainListaSimple.ts`.

## Bottom-up

Nodo → primero → insertarInicio → MainListaSimple.

## Top-down

Bosqueja `MainListaSimple.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `lista_simple.ts`. Completa el cliente al final.

## Híbrido y comprobación

Dibuja dos inserciones y explica por qué el nuevo nodo apunta al anterior.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
