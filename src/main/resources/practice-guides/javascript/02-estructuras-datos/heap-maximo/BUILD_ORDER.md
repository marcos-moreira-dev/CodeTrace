# Heap máximo — JavaScript ES2022

## Concepto

El padre es mayor o igual que sus hijos. El arreglo no está ordenado totalmente; la raíz es el máximo.

## Bottom-up

1. `HeapMaximo.js` — HeapMaximo, insertar con ascenso y extraer con descenso. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar 4,1,9,7,2 y extraer 9,7,4,2,1.
2. `HeapMaximo.js` — Definir el comportamiento que necesita el cliente: HeapMaximo, insertar con ascenso y extraer con descenso.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check HeapMaximo.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Max heap correcto
```

Esta guía se consulta, no se mecanografía.
