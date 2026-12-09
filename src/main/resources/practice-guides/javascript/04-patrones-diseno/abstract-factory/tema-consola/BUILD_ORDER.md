# Abstract Factory — JavaScript ES2022

## Concepto

Cada fábrica produce dos objetos de presentación del mismo tema; no son controles gráficos reales ni interfaces nominales.

## Bottom-up

1. `Familias.js` — Texto, FabricaClara y FabricaOscura. Exportar el contrato necesario con module.exports.
2. `main.js` — Invocar pantalla con ambas familias.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Invocar pantalla con ambas familias.
2. `Familias.js` — Definir el comportamiento que necesita el cliente: Texto, FabricaClara y FabricaOscura.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Familias.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ OK ] / Ventana clara < OK > / Ventana oscura
```

Esta guía se consulta, no se mecanografía.
