# Modelo, vista y controlador

Bando y EstadoRehen delimitan estados. ObjetoVirtual y MapaPartida son datos; Jugador, Equipo y Rehen forman el modelo. EstadoPartida concentra marcador, reloj e historial. VistaConsola lee y presenta. ControladorPartida prepara y coordina. Requiere los patrones que usa el controlador y el modelo; consulta ../BUILD_ORDER.md.

## Bottom-up
1. `Bando.java`
2. `EstadoRehen.java`
3. `ObjetoVirtual.java`
4. `MapaPartida.java`
5. `Jugador.java`
6. `Equipo.java`
7. `Rehen.java`
8. `EstadoPartida.java`
9. `VistaConsola.java`
10. `ControladorPartida.java`

## Top-down
Bosqueja `../MainCounterStrike.java` y la operación de la fachada; identifica los contratos del modelo, vista y controlador. Consulta la guía principal.

## Híbrido
Escribe enums y records, después entidades; prueba el estado de una ronda, luego la vista y finalmente el controlador: prepararPartida, presentación, ciclo y reportes.

## Reto
El historial solo admite una victoria por ronda; el modelo rechaza comenzar otra sin registrar la anterior.

Compila desde la raíz Java 21 con los comandos de las cabeceras. Trabaja en una copia.
