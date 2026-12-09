# Deque — JavaScript ES2022

## Concepto

Cuatro operaciones de extremo sobre nodos dobles, no Array.shift ni una colección estándar.

## Bottom-up

1. `DequeCurso.js` — Nodo, DequeCurso, insertarPrimero, insertarUltimo, quitarPrimero y quitarUltimo. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar B, A al inicio y C al final; extraer A,C,B.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar B, A al inicio y C al final; extraer A,C,B.
2. `DequeCurso.js` — Definir el comportamiento que necesita el cliente: Nodo, DequeCurso, insertarPrimero, insertarUltimo, quitarPrimero y quitarUltimo.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check DequeCurso.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 'A', 'C', 'B' ]
```

Esta guía se consulta, no se mecanografía.
