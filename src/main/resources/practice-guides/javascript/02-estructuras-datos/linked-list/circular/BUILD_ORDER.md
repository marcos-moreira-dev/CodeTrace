# Lista circular simple — JavaScript ES2022

## Concepto

El último enlaza al primero; rotar cambia la referencia al último. Recorrer exactamente cantidad nodos evita un bucle infinito.

## Bottom-up

1. `ListaCircular.js` — Nodo, ListaCircular, agregar, rotar y valores. Exportar el contrato necesario con module.exports.
2. `main.js` — Agregar Ana,Luis,Mia y rotar.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Agregar Ana,Luis,Mia y rotar.
2. `ListaCircular.js` — Definir el comportamiento que necesita el cliente: Nodo, ListaCircular, agregar, rotar y valores.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ListaCircular.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 'Luis', 'Mia', 'Ana' ]
```

Esta guía se consulta, no se mecanografía.
