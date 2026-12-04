# Proyecto integrador — TypeScript

MainCounterStrike.ts llama la fachada; el proyecto es una simulación de consola con desenlaces predefinidos, no un motor de videojuegos.

Archivos: `MainCounterStrike.ts`.

## Bottom-up

Estudia los patrones importados, luego Jugador.ts, Rehen.ts, Partida.ts, VistaConsola.ts, ControladorPartida.ts, FachadaCounterStrike.ts y finalmente MainCounterStrike.ts.

## Top-down

Bosqueja `MainCounterStrike.ts` con el resultado deseado; identifica las operaciones y escribe sus colaboradores reales. Completa el cliente al final.

## Híbrido y comprobación

Verifica el marcador final 2–1. Contrasta el guion fijo con la simulación Java.

Trabaja en una copia. Usa las cabeceras de los archivos para compilar la unidad con `tsc --strict --target ES2022 --module commonjs`. Para comprobar conjuntamente todos los ejemplos independientes, añade `--moduleDetection force` (evita compartir ámbito global). Ejecuta los clientes existentes con Node; si el archivo no tiene ejecución propia, usa un cliente temporal. No se necesita un framework.

## Diagrama explicativo

![Flujo conceptual](arquitectura.svg)
