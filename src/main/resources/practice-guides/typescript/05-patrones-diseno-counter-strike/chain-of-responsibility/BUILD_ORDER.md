# Chain of Responsibility — TypeScript 5.9

## Concepto y papel en el integrador

Cada manejador compara el tipo del aviso y responde o delega al siguiente. Si nadie coincide, devuelve un mensaje de ausencia de responsable. No distribuye a todos los suscriptores.

El módulo es utilizado por la partida principal. Su Main local es una demostración autónoma y no es importado por la fachada.

## Bottom-up

1. `Cadena.ts` — TipoAviso, Aviso, Manejador y crearCadena.
2. `MainCadena.ts` — Ejecutar avisos de rehén, rival, equipo y otro.

## Top-down

1. `MainCadena.ts` — Bosquejar el resultado: Ejecutar avisos de rehén, rival, equipo y otro.
2. `Cadena.ts` — Deducir el contrato e implementar: TipoAviso, Aviso, Manejador y crearCadena.
3. `MainCadena.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Cadena.ts MainCadena.ts
node dist/MainCadena.js
```

Resultado esperado:

```text
Rescate: rehén virtual liberado
Reconocimiento: rival marcado en el minimapa
Inventario: MP9 registrado como objeto virtual
Sin responsable: evento del servidor no reconocido
```

## Reto

Trazar el recorrido de un aviso otro.

Esta guía se consulta, no se mecanografía.
