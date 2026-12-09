# Simulador de partidas — dominio

El programa representa una partida ficticia mediante un modelo de consola para estudiar patrones de diseño. Incluye sala, equipos CT y T, rondas, personajes no jugables (NPC), inventario virtual, créditos, marcador, reloj e historial. No hay simulación física ni red.

## Entidades y reglas

- Jugador conserva alias, bando, vida, armadura, créditos e inventario. Comprar rechaza un precio negativo o superior al saldo sin aplicar cambios.
- Rehen conserva ficha, integridad, calma, progreso, escolta y estado. Rescatar requiere un jugador CT y estado Retenido; transita por Escoltado y Rescatado en una sola llamada. El progreso es narrativo, no espacial.
- Partida posee vectores de jugadores y NPC por valor, además de Marcador e historial. IniciarRonda (iniciar_ronda en el código) reinicia reloj, vida, armadura y objetivo, no créditos ni puntos acumulados.
- Registrar modifica el marcador real y agrega el motivo textual al historial. La vista lee datos por referencia constante; no concede créditos o puntos.

## Sesión y economía

Los desenlaces están fijados en true, false, true. La sala se configura para tres rondas. Astra empieza con 1600 créditos, recibe 300 por ronda y adquiere una ficha virtual por 950 en la segunda: termina con 1550 créditos. El marcador final es CT 2 — T 1. Economia describe políticas mediante funciones; no cambia por sí misma el saldo.

## Particularidades de C++

Los vectores de Partida poseen sus elementos. El controlador toma referencias a los elementos existentes y no redimensiona los vectores mientras las usa. La fachada crea una vista y un controlador locales, y devuelve el modelo por valor. El observable local captura el controlador para llamar a la vista y se destruye antes de que termine la fachada. La propiedad exclusiva de recursos y manejadores se expresa mediante unique_ptr.

El proyecto no es una implementación de las reglas oficiales del videojuego. Las demos adicionales de patrones no se ejecutan dentro de la partida.

Consulta BUILD_ORDER.md para reconstruirlo.
