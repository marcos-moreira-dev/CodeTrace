# factory-method — TypeScript

CreadorReporte fija publicar y delega crear; los productos son objetos con exportar.

Archivos: `Exportadores.ts`, `MainExportadores.ts`.

## Bottom-up

Exportador → CreadorReporte → CreadorTexto y CreadorCsv → MainExportadores.

## Top-down

Bosqueja `MainExportadores.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales: `Exportadores.ts`. Completa el cliente al final.

## Híbrido y comprobación

Compara los dos formatos con siete puntos.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
