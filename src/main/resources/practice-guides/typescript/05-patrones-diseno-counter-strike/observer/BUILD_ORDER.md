# Observer — TypeScript 5.9

## Concepto y papel en el integrador

Set de receptores deduplica referencias de callbacks. suscribir devuelve una función de cancelación; anotar publica una instantánea de receptores. No conserva el marcador autoritativo.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `MarcadorObservable.ts` — Bando, EventoMarcador, Receptor y MarcadorObservable.
2. `MainMarcadorObservable.ts` — Suscribir, publicar CT=2 y T=1, cancelar.

## Top-down

1. `MainMarcadorObservable.ts` — Bosquejar el resultado: Suscribir, publicar CT=2 y T=1, cancelar.
2. `MarcadorObservable.ts` — Deducir el contrato e implementar: Bando, EventoMarcador, Receptor y MarcadorObservable.
3. `MainMarcadorObservable.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist MarcadorObservable.ts MainMarcadorObservable.ts
node dist/MainMarcadorObservable.js
```

Resultado esperado:

```text
HUD: CT=2
HUD: T=1
```

## Reto

En una copia, publicar después de cancelar; el cliente original no comprueba ese caso.

Esta guía se consulta, no se mecanografía.
