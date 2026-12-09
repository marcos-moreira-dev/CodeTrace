# Command — JavaScript ES2022

## Concepto

El objeto comando conserva el texto previo del editor. El historial LIFO está en el cliente.

## Bottom-up

1. `Comandos.js` — Editor, AgregarTexto, ejecutar y deshacer. Exportar el contrato necesario con module.exports.
2. `main.js` — Agregar Hola y mundo, deshacer la última acción.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Agregar Hola y mundo, deshacer la última acción.
2. `Comandos.js` — Definir el comportamiento que necesita el cliente: Editor, AgregarTexto, ejecutar y deshacer.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Comandos.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Hola
```

Esta guía se consulta, no se mecanografía.
