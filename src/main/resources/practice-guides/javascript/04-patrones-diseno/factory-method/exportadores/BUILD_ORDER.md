# Factory Method — JavaScript ES2022

## Concepto

Creador fija preparar y delega crear en una subclase. El método base crear lanza un error si no se especializa.

## Bottom-up

1. `creadores.js` — Creador, ExportadorTexto y CreadorTexto. Exportar el contrato necesario con module.exports.
2. `main.js` — Preparar Factura 001.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Preparar Factura 001.
2. `creadores.js` — Definir el comportamiento que necesita el cliente: Creador, ExportadorTexto y CreadorTexto.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check creadores.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
TXT: Factura 001
```

Esta guía se consulta, no se mecanografía.
