# Decorator funcional — TypeScript 5.9

## Concepto y papel en el integrador

urgente y deRonda devuelven funciones que envuelven otra función del mismo tipo y prefijan su resultado. No ejecutan el aviso hasta invocar la función devuelta.

Es una demostración adicional; la partida principal no importa este módulo.

## Bottom-up

1. `Avisos.ts` — AvisoEquipo, urgente y deRonda.
2. `MainAvisos.ts` — Componer prefijos y llamar mensaje.

## Top-down

1. `MainAvisos.ts` — Bosquejar el resultado: Componer prefijos y llamar mensaje.
2. `Avisos.ts` — Deducir el contrato e implementar: AvisoEquipo, urgente y deRonda.
3. `MainAvisos.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Avisos.ts MainAvisos.ts
node dist/MainAvisos.js
```

Resultado esperado:

```text
[RONDA 12] [URGENTE] Rehén virtual rescatado
```

## Reto

Invertir la composición y predecir los prefijos.

Esta guía se consulta, no se mecanografía.
