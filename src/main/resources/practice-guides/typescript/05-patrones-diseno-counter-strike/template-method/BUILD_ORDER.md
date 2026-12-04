# template-method — TypeScript

Reporte fija generar; subclases especializan encabezado y detalle.

Archivos: `MainReportes.ts`, `Reportes.ts`.

## Bottom-up

Clase abstracta → texto → CSV → MainReportes.

## Top-down

Bosqueja `MainReportes.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Reportes.ts`. Completa el cliente al final.

## Híbrido y comprobación

Comprueba los formatos con el mismo mapa y puntuación.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
