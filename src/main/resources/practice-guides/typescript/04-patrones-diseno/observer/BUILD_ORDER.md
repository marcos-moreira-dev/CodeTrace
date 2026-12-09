# Observer con bus — TypeScript 5.9

## Concepto

Evento lleva tipo y detalle; Observador es una firma de callback. El bus notifica síncronamente a los registrados. No hay desuscripción, deduplicación ni persistencia.

## Bottom-up

1. `Evento.ts` — Declarar Evento y Observador.
2. `BusEventos.ts` — Importar tipos y definir BusEventos.registrar y emitir.
3. `MainObserver.ts` — Registrar un callback y emitir un evento venta con detalle Factura 001.

## Top-down

1. `MainObserver.ts` — Bosquejar el uso y resultado: Registrar un callback y emitir un evento venta con detalle Factura 001.
2. `BusEventos.ts` — Importar tipos y definir BusEventos.registrar y emitir.
3. `Evento.ts` — Declarar Evento y Observador.
4. `MainObserver.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Evento.ts BusEventos.ts MainObserver.ts
node dist/MainObserver.js
```

Resultado esperado:

```text
venta Factura 001
```

## Reto

Registrar dos observadores y verificar ambos; no confundir con observer/basico.

Esta guía se consulta, no se mecanografía.
