# Modelo, vista y controlador — Java 21

## Responsabilidades

Bando y EstadoRehen delimitan valores. ObjetoVirtual y MapaPartida son records; Jugador, Equipo y Rehen representan entidades. EstadoPartida concentra las reglas del ciclo de ronda, marcador e historial. VistaConsola presenta y ControladorPartida coordina. No hay persistencia en esta carpeta.

## Bottom-up

1. Preparar ConfiguracionSala y las fuentes de Command según sus guías.
2. `Bando.java` — Definir CT y T.
3. `EstadoRehen.java` — Definir estados del objetivo.
4. `ObjetoVirtual.java` — Definir ficha y validar sus valores.
5. `MapaPartida.java` — Definir escenario y duración.
6. `Jugador.java` — Definir ficha, saldo, compra y reinicio.
7. `Equipo.java` — Agrupar jugadores del mismo bando.
8. `Rehen.java` — Definir ficha, reinicio, escolta y progreso.
9. `EstadoPartida.java` — Componer configuración, mapa, equipos, NPC, reloj, marcador e historial.
10. `VistaConsola.java` — Presentar estado y eventos sin modificarlo.
11. `ControladorPartida.java` — Preparar sesión y coordinar las rondas y patrones.

Antes de completar ControladorPartida, preparar Adapter, Builder, Chain, Composite, Observer, Strategy, Decorator, Abstract Factory y Factory Method conforme a la guía raíz.

## Top-down

1. `ControladorPartida.java` — Bosquejar simular y prepararPartida.
2. `VistaConsola.java` — Definir las operaciones de presentación.
3. `EstadoPartida.java` — Definir contrato de ciclo de ronda y consultas.
4. `Equipo.java` — Definir composición.
5. `Jugador.java` — Definir economía e inventario.
6. `Rehen.java` — Definir objetivo y reglas.
7. `Bando.java` — Definir CT y T.
8. `EstadoRehen.java` — Definir estados del objetivo.
9. `ObjetoVirtual.java` — Definir ficha y validar sus valores.
10. `MapaPartida.java` — Definir escenario y duración.
11. `EstadoPartida.java` — Completar invariantes con Command y configuración.
12. `VistaConsola.java` — Completar presentación.
13. `ControladorPartida.java` — Completar las colaboraciones con patrones.

## Híbrido y comprobación

Comprueba las entidades, después una ronda y finalmente la fachada con el cliente raíz. No hay Main en esta carpeta. Consulta BUILD_ORDER.md de la raíz para compilar la unidad completa.

En una copia verifica que no se pueda registrar dos veces la misma ronda, comenzar la siguiente sin registrar la anterior, ni dejar el reloj negativo. El historial debe sobrevivir al reinicio de los objetivos.
