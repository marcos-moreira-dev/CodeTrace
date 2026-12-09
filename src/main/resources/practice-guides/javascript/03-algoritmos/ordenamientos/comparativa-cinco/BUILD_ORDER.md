# Cinco ordenamientos — JavaScript ES2022

## Concepto

Cinco funciones modifican el arreglo. El cliente verifica salidas, no mide tiempos ni demuestra estabilidad.

## Bottom-up

1. `Ordenadores.js` — insercion, burbuja, mezcla, heap y rapido. Exportar el contrato necesario con module.exports.
2. `main.js` — Probar cada algoritmo con copias de la misma entrada, vacíos y repetidos.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Probar cada algoritmo con copias de la misma entrada, vacíos y repetidos.
2. `Ordenadores.js` — Definir el comportamiento que necesita el cliente: insercion, burbuja, mezcla, heap y rapido.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Ordenadores.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

Cada método imprime [1, 2, 3, 5, 7, 8, 9], con su nombre.

Esta guía se consulta, no se mecanografía.
