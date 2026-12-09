# Command — TypeScript 5.9

## Concepto y papel en el integrador

Marcador conserva los puntos; SumarCt encapsula una modificación reversible y evita ejecutar o deshacer dos veces seguidas. El comando no guarda una copia del marcador.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Comandos.ts` — Marcador, Comando y SumarCt.
2. `MainComandos.ts` — Ejecutar y deshacer sobre el mismo marcador.

## Top-down

1. `MainComandos.ts` — Bosquejar el resultado: Ejecutar y deshacer sobre el mismo marcador.
2. `Comandos.ts` — Deducir el contrato e implementar: Marcador, Comando y SumarCt.
3. `MainComandos.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Comandos.ts MainComandos.ts
node dist/MainComandos.js
```

Resultado esperado:

```text
Tras ejecutar: CT=1
Tras deshacer: CT=0
```

## Reto

Comprobar el error al deshacer antes de ejecutar.

Esta guía se consulta, no se mecanografía.
