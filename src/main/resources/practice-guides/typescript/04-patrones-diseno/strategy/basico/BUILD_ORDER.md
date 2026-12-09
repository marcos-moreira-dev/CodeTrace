# Strategy — TypeScript 5.9

## Concepto

Facturador delega en Descuento.aplicar. Se usa una clase y un objeto literal con método compatible, no una función desnuda. El modelo no es un cálculo fiscal ni valida NaN.

## Bottom-up

1. `strategy.ts` — Definir Descuento, DescuentoFijo y Facturador.
2. `MainStrategy.ts` — Comparar política normal y descuento fijo 10% sobre 100.

## Top-down

1. `MainStrategy.ts` — Bosquejar el uso y resultado: Comparar política normal y descuento fijo 10% sobre 100.
2. `strategy.ts` — Definir Descuento, DescuentoFijo y Facturador.
3. `MainStrategy.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist strategy.ts MainStrategy.ts
node dist/MainStrategy.js
```

Resultado esperado:

```text
100 90
```

## Reto

Añadir una estrategia mediante objeto literal sin modificar Facturador.

Esta guía se consulta, no se mecanografía.
