# Proyecto integrador — TypeScript 5.9

## Dominio y alcance

El simulador de consola estudia patrones de diseño mediante una partida ficticia de tres rondas. Una sala configura mapa y número de rondas. Jugador conserva alias, bando, saldo e inventario virtual; una compra exige precio entero no negativo y crédito suficiente. Rehen es un NPC con ficha, calma, progreso y estado RETENIDO, ESCOLTADO o RESCATADO. La transición de rescate es abstracta y ocurre en una llamada, no hay movimiento físico.

Partida conserva equipos, NPC, reloj, marcador e historial. IniciarRonda restablece reloj, vida, armadura y objetivo, sin reiniciar créditos, inventario ni marcador. El historial almacena descripciones del resultado, no referencias a entidades que luego se reinician. Economia describe planes mediante funciones, pero no modifica el saldo. El controlador decide el resultado y el modelo lo registra.

Los desenlaces son true, false, true: CT 2 — T 1. Astra comienza con 1600 créditos, recibe 300 por ronda y gasta 950 en una ficha virtual en la segunda; termina con 1550. VistaPartida permite sustituir la vista de consola, sin convertir el modelo en una aplicación web. No es un motor de juego, sistema de red, ni implementación de reglas oficiales.

## Preparación

Copia la unidad completa, conservando rutas relativas de importación. Hay 33 archivos fuente: 13 pares módulo/cliente de patrón, cinco fuentes de infraestructura, una fachada y un cliente raíz. Para reconstruir la partida principal se requieren 15 archivos; las 18 fuentes restantes son los 13 clientes locales y cinco módulos adicionales. No se inventan clases adicionales.

## Bottom-up — partida principal

1. `observer/MarcadorObservable.ts` — Definir Bando, eventos y suscripción; los tipos son necesarios para Jugador y VistaPartida.
2. `command/Comandos.ts` — Definir el marcador autoritativo y el comando reversible.
3. `infraestructura/Jugador.ts` — Definir ObjetoVirtual, saldo, compra y preparación.
4. `infraestructura/Rehen.ts` — Definir EstadoRehen, ficha y transiciones.
5. `infraestructura/Partida.ts` — Componer equipos, NPC, reloj, marcador e historial.
6. `adapter/Ping.ts` — Adaptar el dato de telemetría.
7. `builder/Sala.ts` — Construir la configuración de sala.
8. `chain-of-responsibility/Cadena.ts` — Clasificar avisos.
9. `composite/Recursos.ts` — Contar recursos ficticios.
10. `factory-method/Exportadores.ts` — Generar reporte final.
11. `strategy/Economia.ts` — Definir políticas de descripción del saldo.
12. `infraestructura/VistaConsola.ts` — Declarar VistaPartida y su implementación de consola.
13. `infraestructura/ControladorPartida.ts` — Coordinar el guion, actualizar modelo y emitir eventos.
14. `facade/FachadaCounterStrike.ts` — Ensamblar controlador y vista sustituible.
15. `MainCounterStrike.ts` — Invocar jugarPartida().

## Top-down — partida principal

1. `MainCounterStrike.ts` — Bosquejar la entrada sin argumentos.
2. `facade/FachadaCounterStrike.ts` — Definir jugarPartida(vista?) y el resultado.
3. `infraestructura/ControladorPartida.ts` — Bosquejar simular y los colaboradores necesarios.
4. `infraestructura/VistaConsola.ts` — Definir el contrato VistaPartida.
5. `infraestructura/Partida.ts` — Definir el modelo de ronda.
6. `infraestructura/Jugador.ts` — Concretar jugador, créditos y compra.
7. `infraestructura/Rehen.ts` — Concretar estado del objetivo.
8. `observer/MarcadorObservable.ts` — Definir Bando, eventos y notificación.
9. `command/Comandos.ts` — Resolver el marcador y el comando que usa Partida.
10. `adapter/Ping.ts` — Adaptar el dato de telemetría.
11. `builder/Sala.ts` — Construir la configuración de sala.
12. `chain-of-responsibility/Cadena.ts` — Clasificar avisos.
13. `composite/Recursos.ts` — Contar recursos ficticios.
14. `factory-method/Exportadores.ts` — Generar reporte final.
15. `strategy/Economia.ts` — Definir políticas de descripción del saldo.
16. `infraestructura/Partida.ts` — Completar las operaciones del modelo.
17. `infraestructura/VistaConsola.ts` — Implementar la presentación.
18. `infraestructura/ControladorPartida.ts` — Completar el guion y la cancelación de suscripción.
19. `facade/FachadaCounterStrike.ts` — Completar la composición.
20. `MainCounterStrike.ts` — Verificar la ejecución.

El boceto inicial puede no compilar. La importación de tipos se distingue de la creación de instancias y la invocación de funciones.

## Demostraciones independientes

- `abstract-factory/MainFamiliasHud.ts` — Abstract Factory; demostración adicional, no requerida por la partida.
- `adapter/MainPing.ts` — Adapter; demostración de un módulo utilizado por la partida.
- `builder/MainSala.ts` — Builder; demostración de un módulo utilizado por la partida.
- `chain-of-responsibility/MainCadena.ts` — Chain of Responsibility; demostración de un módulo utilizado por la partida.
- `command/MainComandos.ts` — Command; demostración de un módulo utilizado por la partida.
- `composite/MainRecursos.ts` — Composite; demostración de un módulo utilizado por la partida.
- `decorator/MainAvisos.ts` — Decorator funcional; demostración adicional, no requerida por la partida.
- `factory-method/MainExportadores.ts` — Factory Method; demostración de un módulo utilizado por la partida.
- `factory/MainChat.ts` — Fábrica simple; demostración adicional, no requerida por la partida.
- `observer/MainMarcadorObservable.ts` — Observer; demostración de un módulo utilizado por la partida.
- `strategy-puntuacion/MainReglas.ts` — Strategy de puntuación; demostración adicional, no requerida por la partida.
- `strategy/MainEconomia.ts` — Strategy de economía; demostración de un módulo utilizado por la partida.
- `template-method/MainReportes.ts` — Template Method; demostración adicional, no requerida por la partida.

Cada subcarpeta tiene su propia guía. No hay selector de argumentos en MainCounterStrike.ts: las demos se ejecutan mediante su Main local.

## Híbrido

1. Reconstruir marcador y entidades; probar reinicio, compra y estado.
2. Añadir la vista y colaboradores de los patrones que usa la partida.
3. Completar controlador y fachada; probar una sesión.
4. Estudiar las demostraciones locales independientemente, sin forzarlas dentro del controlador.

## Comprobación

Desde una copia de la raíz de esta unidad con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist MainCounterStrike.ts
node dist/MainCounterStrike.js
```

El compilador sigue los imports. Para una demo local, compila su propio Main desde la subcarpeta siguiendo su guía; no es necesario incluir otros clientes. No se necesita npm ni un framework.

Comprobar el marcador final CT 2 — T 1, Resultado: Gana CT, Créditos Astra: 1550 y Reporte: CT=2.

## Arquitectura

![Fachada y contrato de vista](arquitectura.svg)

Las flechas de llamada representan objetos en ejecución; las relaciones de contrato distinguen la interfaz VistaPartida de la implementación concreta VistaConsola. El controlador recibe una instancia que satisface el contrato. La vista lee el modelo; el marcador autoritativo pertenece a Partida.
