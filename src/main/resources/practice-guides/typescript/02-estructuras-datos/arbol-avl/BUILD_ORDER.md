# arbol-avl — TypeScript

Nodo guarda altura e hijos; las rotaciones recuperan el balance.

Archivos: `ArbolAVL.ts`, `MainArbolAVL.ts`.

## Bottom-up

Nodo → altura/actualizar → rotaciones → insertar → inorden/validar → cliente.

## Top-down

Bosqueja `MainArbolAVL.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `ArbolAVL.ts`. Completa el cliente al final.

## Híbrido y comprobación

Inserta 1,2,3 y dibuja la rotación izquierda.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
