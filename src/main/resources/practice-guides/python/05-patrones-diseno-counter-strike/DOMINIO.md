# Simulador de partidas — dominio

## Qué representa

El ejercicio emplea conceptos de un videojuego competitivo para estudiar patrones de diseño que colaboran en un programa de consola. Una partida reúne dos equipos (CT y T), una sala, rondas, personajes no jugables (NPC), créditos virtuales, un marcador e historial. El objetivo ficticio de una ronda se representa mediante un cambio de estado de un NPC; no se simula desplazamiento espacial ni combate.

## Entidades y reglas

- Jugador conserva alias, bando, créditos, vida, armadura e inventario virtual. Comprar un objeto reduce el saldo solo si el precio no es negativo y hay crédito suficiente.
- Rehen conserva nombre, ubicación descriptiva, integridad, calma y progreso abstracto. Su estado pasa de RETENIDO a ESCOLTADO y RESCATADO dentro de una invocación; no hay simulación temporal de la escolta. Solo se admite un jugador CT y un NPC retenido.
- Partida conserva equipos, NPC, marcador, historial y reloj. Al iniciar una ronda restablece reloj, vida, armadura y atributos de objetivo, pero conserva créditos, inventario e historial.
- El marcador registra el resultado de cada ronda. El controlador determina el ganador y la vista lo presenta. El historial conserva texto del resultado, no referencias a NPC que se reinician.

## Economía y flujo

Se ejecutan tres rondas con desenlaces fijados [True, False, True], equivalentes al ejemplo común de la colección. Astra comienza con 1600 créditos y recibe 300 por ronda; en la segunda adquiere una ficha virtual de 950 créditos. Termina con 1550 créditos. Las políticas de economía generan texto descriptivo, no descuentan dinero por sí mismas.

El resultado final es CT 2 — T 1. La vista de consola conserva sus propios puntos de presentación y recibe notificaciones del marcador observable. No es el marcador autoritativo.

## Alcance

No es un motor de juego, servidor multijugador, simulador físico, sistema de red, ni implementación de reglas oficiales. Los patrones que no participan en la partida principal disponen de demos independientes; no hay que forzarlos dentro de la arquitectura.

Consulta BUILD_ORDER.md en esta carpeta para reconstruir el programa.
