# abstract-factory — TypeScript

FamiliaTema implementa FamiliaHud; dos contratos de etiquetas se construyen mediante objetos con funciones.

Archivos: `FamiliasHud.ts`, `MainFamiliasHud.ts`.

## Bottom-up

Contratos → FamiliaTema → MainFamiliasHud.

## Top-down

Bosqueja `MainFamiliasHud.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `FamiliasHud.ts`. Completa el cliente al final.

## Híbrido y comprobación

Cambia CLARO/OSCURO; los clientes usan el mismo contrato.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
