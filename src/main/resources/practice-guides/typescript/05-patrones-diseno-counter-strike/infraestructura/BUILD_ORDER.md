# infraestructura — TypeScript

Jugador y Rehen son entidades; Partida guarda marcador e historial. VistaPartida es el contrato de presentación y ControladorPartida coordina los módulos.

Archivos: `ControladorPartida.ts`, `Jugador.ts`, `Partida.ts`, `Rehen.ts`, `VistaConsola.ts`.

## Bottom-up

Jugador.ts → Rehen.ts → Partida.ts → VistaConsola.ts → ControladorPartida.ts. Requiere Command, Observer y los otros imports del controlador.

## Top-down

Esboza un ejemplo de entrada y salida y los tipos o funciones requeridos; implementa los pasos de la unidad. No inventes clases ni archivos para ejemplos autónomos.

## Híbrido y comprobación

Sustituye la vista en una copia para observar el flujo de eventos; no conviertas el proyecto en una aplicación web.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.
