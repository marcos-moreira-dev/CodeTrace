# Hash abierto — JavaScript ES2022

## Concepto

Sondeo lineal en capacidad fija; actualización no incrementa cantidad. No hay borrado ni redimensionamiento. A y B no colisionan en dos celdas; C intenta ocupar una tabla llena.

## Bottom-up

1. `HashAbierto.js` — HashAbierto, indice con hash de 32 bits, poner y buscar. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar A,B, actualizar A y buscar Z; comprobar rechazo de C.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar A,B, actualizar A y buscar Z; comprobar rechazo de C.
2. `HashAbierto.js` — Definir el comportamiento que necesita el cliente: HashAbierto, indice con hash de 32 bits, poner y buscar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check HashAbierto.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Sondeo verificado
```

Esta guía se consulta, no se mecanografía.
