# Decorator — JavaScript ES2022

## Concepto

Prefijo envuelve un objeto con enviar y conserva el contrato al delegar.

## Bottom-up

1. `notificadores.js` — Consola y Prefijo. Exportar el contrato necesario con module.exports.
2. `main.js` — Enviar Servicio activo mediante el prefijo [INFO].

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Enviar Servicio activo mediante el prefijo [INFO].
2. `notificadores.js` — Definir el comportamiento que necesita el cliente: Consola y Prefijo.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check notificadores.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[INFO] Servicio activo
```

Esta guía se consulta, no se mecanografía.
