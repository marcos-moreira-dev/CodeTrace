# Builder — JavaScript ES2022

## Concepto

Construcción gradual con validación final. Object.freeze protege el objeto y su arreglo de cabeceras copiado; no se realiza HTTP.

## Bottom-up

1. `Solicitud.js` — SolicitudBuilder, métodos fluidos y construir. Exportar el contrato necesario con module.exports.
2. `main.js` — Crear POST /facturas con una cabecera.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Crear POST /facturas con una cabecera.
2. `Solicitud.js` — Definir el comportamiento que necesita el cliente: SolicitudBuilder, métodos fluidos y construir.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Solicitud.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
POST /facturas (1 cabecera)
```

Esta guía se consulta, no se mecanografía.
