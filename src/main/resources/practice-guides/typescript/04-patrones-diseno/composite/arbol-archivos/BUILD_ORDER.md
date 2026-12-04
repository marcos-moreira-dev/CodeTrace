# arbol-archivos — TypeScript

Elementos.ts representa hojas y compuestos con un mismo contrato.

Archivos: `Elementos.ts`, `MainComposite.ts`.

## Bottom-up

Contrato → hoja → carpeta → cliente con anidación.

## Top-down

Bosqueja `MainComposite.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Elementos.ts`. Completa el cliente al final.

## Híbrido y comprobación

Calcula el tamaño recursivo sin introducir ciclos.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
