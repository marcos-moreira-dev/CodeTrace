# Facade — TypeScript

FachadaCounterStrike ofrece jugarPartida(vista?) y devuelve Partida. Si no recibe vista, crea VistaConsola. No existe un Main local de Facade; la entrada está en ../MainCounterStrike.ts.

## Bottom-up

1. `../infraestructura/Partida.ts` — preparar el modelo y sus colaboradores.
2. `../infraestructura/VistaConsola.ts` — preparar VistaPartida y VistaConsola.
3. `../infraestructura/ControladorPartida.ts` — preparar la coordinación y los patrones importados.
4. `FachadaCounterStrike.ts` — componer controlador con la vista.
5. `../MainCounterStrike.ts` — invocar la fachada.

## Top-down

1. `../MainCounterStrike.ts` — bosquejar el uso de jugarPartida().
2. `FachadaCounterStrike.ts` — definir el contrato de entrada y salida.
3. `../infraestructura/ControladorPartida.ts` — definir simular.
4. `../infraestructura/VistaConsola.ts` — definir el contrato sustituible.
5. `../infraestructura/Partida.ts` — completar el modelo según la guía de infraestructura.
6. `FachadaCounterStrike.ts` — completar la composición.
7. `../MainCounterStrike.ts` — ejecutar.

## Híbrido y comprobación

Ejecuta el cliente raíz conforme a su BUILD_ORDER.md. En una copia, proporciona una VistaPartida que almacene eventos en lugar de imprimirlos; verificar que jugarPartida devuelve el modelo con marcador 2–1. Los bocetos pueden no compilar hasta completar dependencias.
