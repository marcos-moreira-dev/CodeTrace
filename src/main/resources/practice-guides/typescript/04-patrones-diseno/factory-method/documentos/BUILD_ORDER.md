# Factory Method — TypeScript 5.9

## Concepto

Creador fija preparar y delega crear en una subclase; el producto implementa Exportador. No equivale a una función de fábrica simple.

## Bottom-up

1. `FactoryMethod.ts` — Definir Exportador, ExportadorTexto, Creador y CreadorTexto.
2. `MainFactoryMethod.ts` — Preparar Factura 001 usando el tipo Creador.

## Top-down

1. `MainFactoryMethod.ts` — Bosquejar el uso y resultado: Preparar Factura 001 usando el tipo Creador.
2. `FactoryMethod.ts` — Definir Exportador, ExportadorTexto, Creador y CreadorTexto.
3. `MainFactoryMethod.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist FactoryMethod.ts MainFactoryMethod.ts
node dist/MainFactoryMethod.js
```

Resultado esperado:

```text
TXT: Factura 001
```

## Reto

Añadir otro creador sin cambiar preparar.

Esta guía se consulta, no se mecanografía.
