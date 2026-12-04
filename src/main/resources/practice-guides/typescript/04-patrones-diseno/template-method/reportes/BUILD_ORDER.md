# reportes — TypeScript

ProcesoReporte organiza encabezado, detalle y pie; las subclases cambian el formato. TypeScript no tiene final para métodos. CSV admite títulos simples.

Archivos: `MainTemplateMethod.ts`, `Reportes.ts`.

## Bottom-up

Clase base → texto → CSV → cliente; prueba un título distinto de ventas.

## Top-down

Bosqueja `MainTemplateMethod.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Reportes.ts`. Completa el cliente al final.

## Híbrido y comprobación

inventario,8 debe conservar inventario, no un título fijo.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
