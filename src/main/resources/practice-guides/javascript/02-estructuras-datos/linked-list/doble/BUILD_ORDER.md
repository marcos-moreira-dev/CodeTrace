# Lista doble — JavaScript ES2022

## Concepto

Dos referencias por nodo permiten recorridos bidireccionales y quitar al final sin recorrer toda la lista.

## Bottom-up

1. `ListaDoble.js` — Nodo, ListaDoble, agregarFinal, quitarFinal y valores. Exportar el contrato necesario con module.exports.
2. `main.js` — Agregar A,B,C, verificar ambos sentidos y quitar C.

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Agregar A,B,C, verificar ambos sentidos y quitar C.
2. `ListaDoble.js` — Definir el comportamiento que necesita el cliente: Nodo, ListaDoble, agregarFinal, quitarFinal y valores.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check ListaDoble.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
[ 'A', 'B' ]
```

Esta guía se consulta, no se mecanografía.
