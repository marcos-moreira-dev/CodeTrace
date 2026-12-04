# unidades — TypeScript

adapter_unidades.ts adapta una interfaz de proveedor a la esperada por el cliente.

Archivos: `adapter_unidades.ts`, `MainAdapter.ts`.

## Bottom-up

Define contrato → proveedor → adaptador → MainAdapter.

## Top-down

Bosqueja `MainAdapter.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `adapter_unidades.ts`. Completa el cliente al final.

## Híbrido y comprobación

Comprueba la conversión usando dos valores.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
