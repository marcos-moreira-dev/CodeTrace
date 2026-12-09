# Adapter — JavaScript ES2022

## Concepto

El proveedor entrega Fahrenheit y el cliente requiere Celsius. Se conserva el proveedor y se adapta por composición.

## Bottom-up

1. `sensores.js` — Legado y Adaptador.leer. Exportar el contrato necesario con module.exports.
2. `main.js` — Convertir 77 Fahrenheit y verificar 25 Celsius.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Convertir 77 Fahrenheit y verificar 25 Celsius.
2. `sensores.js` — Definir el comportamiento que necesita el cliente: Legado y Adaptador.leer.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check sensores.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Celsius: 25
```

Esta guía se consulta, no se mecanografía.
