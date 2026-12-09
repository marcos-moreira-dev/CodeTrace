# Composite — JavaScript ES2022

## Concepto

Archivo y Carpeta comparten bytes(). La carpeta agrega tamaños recursivamente; solo se impiden ciclos directos. Es un modelo en memoria.

## Bottom-up

1. `Elementos.js` — Archivo, Carpeta, agregar y bytes. Exportar el contrato necesario con module.exports.
2. `main.js` — Construir proyecto/src con tamaños 120,80,20.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Construir proyecto/src con tamaños 120,80,20.
2. `Elementos.js` — Definir el comportamiento que necesita el cliente: Archivo, Carpeta, agregar y bytes.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Elementos.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Bytes: 220
```

Esta guía se consulta, no se mecanografía.
