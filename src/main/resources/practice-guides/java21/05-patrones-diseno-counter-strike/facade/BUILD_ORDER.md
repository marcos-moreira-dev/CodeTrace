# Facade: punto de entrada del simulador

No es un ejemplo aislado: depende de infraestructura y su cliente está en ../MainCounterStrike.java. La fachada construye vista y controlador y devuelve EstadoPartida.

## Bottom-up
1. `FachadaCounterStrike.java`

## Top-down
Bosqueja `../MainCounterStrike.java` y la operación de la fachada; identifica los contratos del modelo, vista y controlador. Consulta la guía principal.

## Híbrido
Termina primero el modelo y el controlador descritos en ../infraestructura/BUILD_ORDER.md; escribe la fachada y finalmente MainCounterStrike.

## Reto
Ejecuta el cliente principal y comprueba que la fachada no contiene reglas de la partida.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
