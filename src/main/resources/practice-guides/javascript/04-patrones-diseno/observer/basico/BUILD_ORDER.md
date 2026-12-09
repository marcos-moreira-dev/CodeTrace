# Observer con desuscripción — JavaScript ES2022

## Concepto

Un Set de callbacks evita duplicados; suscribir devuelve una función para cancelar. Publicar recorre una instantánea y es síncrono.

## Bottom-up

1. `Observer.js` — Emisor, suscribir y publicar. Exportar el contrato necesario con module.exports.
2. `main.js` — Publicar 42, cancelar y publicar 99; verificar solo 42 registrado.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Publicar 42, cancelar y publicar 99; verificar solo 42 registrado.
2. `Observer.js` — Definir el comportamiento que necesita el cliente: Emisor, suscribir y publicar.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check Observer.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 42 ]
```

Esta guía se consulta, no se mecanografía.
