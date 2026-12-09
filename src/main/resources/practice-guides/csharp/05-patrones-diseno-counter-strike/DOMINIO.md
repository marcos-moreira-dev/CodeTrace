# Simulador de partidas — dominio

## Qué representa

El programa utiliza conceptos de un videojuego competitivo para estudiar patrones de diseño dentro de un simulador narrativo de consola. Una partida reúne una sala, dos equipos (CT y T), rondas, personajes no jugables (NPC), créditos virtuales, un marcador, reloj e historial. El objetivo ficticio de una ronda se expresa como un cambio de estado, no como desplazamiento físico.

## Entidades y reglas

- Jugador conserva alias, bando, créditos, vida, armadura e inventario virtual. Comprar devuelve false si el precio es negativo o supera el saldo; el rechazo no cambia el estado.
- Rehen contiene ubicación descriptiva, integridad, calma, progreso y estado. Rescatar exige un jugador CT y estado Retenido; pasa por Escoltado hasta Rescatado dentro de una sola llamada. El progreso no representa posiciones espaciales.
- Partida conserva ambos equipos, NPC y un Marcador. IniciarRonda restaura reloj, vida, armadura y estado inicial del objetivo, sin reiniciar economía, inventario ni historial.
- Registrar actualiza el marcador y agrega texto al historial. La vista presenta el estado; no concede puntos ni créditos.

## Flujo de la demostración

Los desenlaces [true, false, true] están fijados para comparar lenguajes. La sesión contiene tres rondas y termina CT 2 — T 1. Los créditos de Astra empiezan en 1600, se incrementan 300 por ronda y se descuentan 950 por una ficha virtual en la segunda ronda: saldo final 1550.

Economia utiliza Func<int, string> para describir una política, sin modificar el saldo. MarcadorObservable publica puntos mediante un evento .NET. La vista presenta ambos equipos al recibir el segundo valor de cada pareja; se desuscribe al terminar la sesión.

## Alcance

No existe motor gráfico, red multijugador, simulación física, ni reglas oficiales del videojuego. Algunos patrones se estudian mediante demos independientes. No deben confundirse con colaboradores necesarios de la partida principal.

Consulta BUILD_ORDER.md para reconstruir el programa.
