# Facade — Java 21

FachadaCounterStrike crea VistaConsola y ControladorPartida con semilla; devuelve EstadoPartida. No implementa reglas de negocio. Su cliente está en ../MainCounterStrike.java; no existe Main local.

## Bottom-up

1. `../infraestructura/EstadoPartida.java` — preparar modelo y dependencias.
2. `../infraestructura/VistaConsola.java` — preparar presentación.
3. `../infraestructura/ControladorPartida.java` — completar coordinación y patrones.
4. `FachadaCounterStrike.java` — crear vista y controlador y delegar simular.
5. `../MainCounterStrike.java` — ejecutar con semilla 42.

## Top-down

1. `../MainCounterStrike.java` — bosquejar solicitud de una sesión.
2. `FachadaCounterStrike.java` — definir jugarPartida(long) y resultado.
3. `../infraestructura/ControladorPartida.java` — definir simular.
4. `../infraestructura/EstadoPartida.java` — concretar estado y reglas conforme a la guía de infraestructura.
5. `../infraestructura/VistaConsola.java` — concretar presentación.
6. Completar los colaboradores de los patrones y el controlador.
7. `FachadaCounterStrike.java` — completar composición.
8. `../MainCounterStrike.java` — comprobar ejecución.

## Híbrido y comprobación

Ejecuta desde la raíz conforme a su BUILD_ORDER.md. En una copia, llama jugarPartida(42) dos veces; verifica que ambas sesiones producen tres registros, marcador 2–1 y saldo final 1550 sin compartir el estado.
