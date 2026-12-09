# Abstract Factory — TypeScript 5.9

## Concepto

Una fábrica entrega dos productos del mismo tema; Boton y Dialogo son contratos de texto y Texto implementa ambos. No hay controles gráficos.

## Bottom-up

1. `Familias.ts` — Declarar Boton, Dialogo y Fabrica; implementar Texto, Claro y Oscuro.
2. `MainAbstractFactory.ts` — Invocar pantalla con ambas fábricas y comprobar coherencia de temas.

## Top-down

1. `MainAbstractFactory.ts` — Bosquejar el uso y resultado: Invocar pantalla con ambas fábricas y comprobar coherencia de temas.
2. `Familias.ts` — Declarar Boton, Dialogo y Fabrica; implementar Texto, Claro y Oscuro.
3. `MainAbstractFactory.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Familias.ts MainAbstractFactory.ts
node dist/MainAbstractFactory.js
```

Resultado esperado:

```text
[ OK ] / Ventana clara < OK > / Ventana oscura
```

## Reto

Añadir una familia sin cambiar pantalla.

Esta guía se consulta, no se mecanografía.
