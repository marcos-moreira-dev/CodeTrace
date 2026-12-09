# Command — TypeScript 5.9

## Concepto

El comando encapsula una edición reversible; Editor es el receptor. El cliente mantiene un historial LIFO y cada comando guarda el texto anterior.

## Bottom-up

1. `Comandos.ts` — Declarar Comando, Editor y AgregarTexto con ejecutar y deshacer.
2. `MainCommand.ts` — Agregar Hola y mundo, deshacer el último y verificar Hola.

## Top-down

1. `MainCommand.ts` — Bosquejar el uso y resultado: Agregar Hola y mundo, deshacer el último y verificar Hola.
2. `Comandos.ts` — Declarar Comando, Editor y AgregarTexto con ejecutar y deshacer.
3. `MainCommand.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Comandos.ts MainCommand.ts
node dist/MainCommand.js
```

Resultado esperado:

```text
Hola
```

## Reto

Deshacer también el primer comando en una copia.

Esta guía se consulta, no se mecanografía.
