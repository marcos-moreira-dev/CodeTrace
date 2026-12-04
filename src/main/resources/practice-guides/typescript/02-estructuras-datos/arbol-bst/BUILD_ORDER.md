# arbol-bst — TypeScript

Arbol<T> recibe un comparador, guarda raíz y descarta duplicados.

Archivos: `Arbol.ts`, `MainArbolBST.ts`.

## Bottom-up

Nodo → constructor y comparación → insertar → inorden → cliente.

## Top-down

Bosqueja `MainArbolBST.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Arbol.ts`. Completa el cliente al final.

## Híbrido y comprobación

Predice el recorrido ascendente de 8,3,10,1,6,4,7.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
