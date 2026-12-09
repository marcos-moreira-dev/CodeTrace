# Inserción binaria — JavaScript ES2022

## Concepto

La búsqueda de posición usa límite superior en prefijo ordenado; los desplazamientos siguen siendo cuadráticos en peor caso.

## Bottom-up

1. `InsercionBinaria.js` — ordenar: buscar, desplazar, insertar. Exportar el contrato necesario con module.exports.
2. `main.js` — Ordenar 5,1,3,3,2 y comprobar arreglo vacío.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Ordenar 5,1,3,3,2 y comprobar arreglo vacío.
2. `InsercionBinaria.js` — Definir el comportamiento que necesita el cliente: ordenar: buscar, desplazar, insertar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check InsercionBinaria.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Insercion binaria: [1, 2, 3, 3, 5]
```

Esta guía se consulta, no se mecanografía.
