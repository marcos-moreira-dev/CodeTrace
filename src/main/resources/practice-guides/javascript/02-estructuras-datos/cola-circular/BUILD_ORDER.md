# Cola circular — JavaScript ES2022

## Concepto

Buffer FIFO fijo con inicio, fin y cantidad; los índices avanzan módulo capacidad.

## Bottom-up

1. `cola.js` — ColaCircular, constructor, encolar y desencolar. Exportar el contrato necesario con module.exports.
2. `main.js` — Llenar con 1,2,3, retirar 1, añadir 4 y vaciar.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Llenar con 1,2,3, retirar 1, añadir 4 y vaciar.
2. `cola.js` — Definir el comportamiento que necesita el cliente: ColaCircular, constructor, encolar y desencolar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check cola.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 2, 3, 4 ]
```

Esta guía se consulta, no se mecanografía.
