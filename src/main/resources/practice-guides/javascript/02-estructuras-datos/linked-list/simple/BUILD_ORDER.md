# Lista simple — JavaScript ES2022

## Concepto

La inserción al inicio cambia la cabeza; el recorrido sigue siguiente hasta null.

## Bottom-up

1. `ListaSimple.js` — Nodo, ListaSimple, agregarPrimero y valores. Exportar el contrato necesario con module.exports.
2. `main.js` — Agregar A,B,C al inicio, verificar cantidad 3.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Agregar A,B,C al inicio, verificar cantidad 3.
2. `ListaSimple.js` — Definir el comportamiento que necesita el cliente: Nodo, ListaSimple, agregarPrimero y valores.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ListaSimple.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 'C', 'B', 'A' ]
```

Esta guía se consulta, no se mecanografía.
