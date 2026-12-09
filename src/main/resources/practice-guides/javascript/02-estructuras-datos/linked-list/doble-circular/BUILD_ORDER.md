# Lista doble circular — JavaScript ES2022

## Concepto

Los enlaces anterior y siguiente cierran un anillo; la dirección y cantidad determinan el recorrido.

## Bottom-up

1. `ListaDobleCircular.js` — Nodo, ListaDobleCircular, agregar y valores(inverso). Exportar el contrato necesario con module.exports.
2. `main.js` — Agregar 2,3,5 y comprobar ambos sentidos.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Agregar 2,3,5 y comprobar ambos sentidos.
2. `ListaDobleCircular.js` — Definir el comportamiento que necesita el cliente: Nodo, ListaDobleCircular, agregar y valores(inverso).
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ListaDobleCircular.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 2, 3, 5 ]
```

Esta guía se consulta, no se mecanografía.
