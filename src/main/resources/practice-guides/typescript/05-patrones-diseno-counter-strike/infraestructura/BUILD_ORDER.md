# Infraestructura del integrador — TypeScript

## Responsabilidades

Jugador y Rehen son entidades; Partida compone el estado y guarda marcador e historial. VistaPartida define un contrato; VistaConsola lo implementa. ControladorPartida orquesta el guion, no sustituye al modelo. Esta carpeta no es un ejecutable autónomo.

## Bottom-up

1. Preparar `../observer/MarcadorObservable.ts` y `../command/Comandos.ts`.
2. `Jugador.ts` — ficha, saldo e inventario.
3. `Rehen.ts` — estados, reinicio y transición.
4. `Partida.ts` — composición, reloj y resultado.
5. `VistaConsola.ts` — contrato e implementación.
6. Preparar los módulos de adapter, builder, chain, composite, factory-method y strategy que importa el controlador.
7. `ControladorPartida.ts` — guion, eventos y finalización.

## Top-down

1. `ControladorPartida.ts` — bosquejar simular y los datos que necesita.
2. `VistaConsola.ts` — declarar VistaPartida.
3. `Partida.ts` — bosquejar los cambios del estado.
4. `Jugador.ts` — definir créditos y operaciones.
5. `Rehen.ts` — definir estados y reinicio.
6. Completar los módulos de patrones enumerados en Bottom-up.
7. `Partida.ts` — completar las reglas del modelo.
8. `VistaConsola.ts` — completar la presentación.
9. `ControladorPartida.ts` — completar la coordinación.

## Híbrido y comprobación

Consulta BUILD_ORDER.md de la raíz y ejecuta el cliente raíz. En una copia puedes inyectar una VistaPartida de prueba a través de la fachada y registrar los eventos, sin cambiar las entidades. El resultado es 2–1 y 1550 créditos para Astra. No conviertas la práctica en una aplicación web.
