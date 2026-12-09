# Strategy — JavaScript ES2022

## Concepto

Una función de primera clase es la política de cálculo. conDescuento devuelve un closure; cobrar valida subtotal y tipo de estrategia, no su resultado.

## Bottom-up

1. `tarifas.js` — conDescuento y cobrar. Exportar el contrato necesario con module.exports.
2. `main.js` — Comparar normal y fidelidad 10% sobre 100.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Comparar normal y fidelidad 10% sobre 100.
2. `tarifas.js` — Definir el comportamiento que necesita el cliente: conDescuento y cobrar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check tarifas.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
100 90
```

Esta guía se consulta, no se mecanografía.
