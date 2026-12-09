# Bus de eventos elemental — JavaScript ES2022

## Concepto

El bus conserva una lista de callbacks y los invoca síncronamente. No implementa desuscripción, deduplicación ni colas asíncronas.

## Bottom-up

1. `BusEventos.js` — BusEventos, registrar y publicar. Exportar el contrato necesario con module.exports.
2. `main.js` — Registrar un callback y publicar Factura 001.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Registrar un callback y publicar Factura 001.
2. `BusEventos.js` — Definir el comportamiento que necesita el cliente: BusEventos, registrar y publicar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check BusEventos.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Factura 001
```

Esta guía se consulta, no se mecanografía.
