# Composite — TypeScript 5.9

## Concepto y papel en el integrador

ArchivoMapa cuenta uno; CarpetaMapa agrega los resultados de sus hijos. La estructura presupone un árbol acíclico. No enumera archivos del disco.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Recursos.ts` — Recurso, ArchivoMapa y CarpetaMapa.
2. `MainRecursos.ts` — Construir la raíz maps con tres hojas.

## Top-down

1. `MainRecursos.ts` — Bosquejar el resultado: Construir la raíz maps con tres hojas.
2. `Recursos.ts` — Deducir el contrato e implementar: Recurso, ArchivoMapa y CarpetaMapa.
3. `MainRecursos.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Recursos.ts MainRecursos.ts
node dist/MainRecursos.js
```

Resultado esperado:

```text
Mapas registrados: 3
```

## Reto

Comparar con el árbol de dos mapas de la partida principal.

Esta guía se consulta, no se mecanografía.
