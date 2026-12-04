# facade — TypeScript

La fachada crea ControladorPartida y admite VistaPartida sustituible. Su cliente está en ../MainCounterStrike.ts.

Archivos: `FachadaCounterStrike.ts`.

## Bottom-up

Modelo y vista → controlador → FachadaCounterStrike.ts → cliente raíz.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Describe cómo pasar una vista de prueba sin tocar el modelo.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
