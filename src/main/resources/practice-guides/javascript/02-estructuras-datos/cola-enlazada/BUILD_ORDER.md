# Cola enlazada — JavaScript ES2022

## Concepto

Nodos dinámicos con extremos primero y ultimo. Al vaciar, ambos vuelven a null.

## Bottom-up

1. `ColaEnlazada.js` — Nodo, ColaEnlazada, encolar, desencolar y cantidad. Exportar el contrato necesario con module.exports.
2. `main.js` — Insertar A,B, vaciar, reutilizar con C.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Insertar A,B, vaciar, reutilizar con C.
2. `ColaEnlazada.js` — Definir el comportamiento que necesita el cliente: Nodo, ColaEnlazada, encolar, desencolar y cantidad.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ColaEnlazada.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Cola enlazada correcta
```

Esta guía se consulta, no se mecanografía.
