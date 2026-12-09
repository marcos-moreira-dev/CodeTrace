# Fábrica simple — TypeScript 5.9

## Concepto y papel en el integrador

crearAviso oculta la construcción de MensajeChat y devuelve MensajeSala. No hay jerarquía de creadores ni transmisión de mensajes por red.

Es una demostración adicional; la partida principal no importa este módulo.

## Bottom-up

1. `Chat.ts` — MensajeSala, MensajeChat y crearAviso.
2. `MainChat.ts` — Crear un aviso y mostrarlo.

## Top-down

1. `MainChat.ts` — Bosquejar el resultado: Crear un aviso y mostrarlo.
2. `Chat.ts` — Deducir el contrato e implementar: MensajeSala, MensajeChat y crearAviso.
3. `MainChat.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Chat.ts MainChat.ts
node dist/MainChat.js
```

Resultado esperado:

```text
Chat de equipo: Ronda iniciada
```

## Reto

Cambiar el texto y contrastar con Factory Method.

Esta guía se consulta, no se mecanografía.
