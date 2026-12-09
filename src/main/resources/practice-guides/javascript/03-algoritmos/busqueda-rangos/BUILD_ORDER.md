# Búsqueda de rangos — JavaScript ES2022

## Concepto

lower encuentra primer valor >= objetivo y upper el primero > objetivo. La entrada ya está ordenada; ambos devuelven posiciones en [0,n].

## Bottom-up

1. `LimitesOrdenados.js` — Funciones lower y upper con búsqueda binaria. Exportar el contrato necesario con module.exports.
2. `main.js` — Buscar 3 y 4 en [1,3,3,3,5,9].

## Top-down

1. `main.js` — Bosquejar el uso del módulo y el resultado: Buscar 3 y 4 en [1,3,3,3,5,9].
2. `LimitesOrdenados.js` — Definir el comportamiento que necesita el cliente: Funciones lower y upper con búsqueda binaria.
3. `main.js` — Completar require y verificar el recorrido original.

## Híbrido

1. Probar una operación mínima en una copia.
2. Completar las restantes operaciones del módulo.
3. Ejecutar el cliente completo y contrastar el resultado.

## Comprobación

Con Node.js 24, desde una copia de esta carpeta:

```sh
node --check LimitesOrdenados.js
node --check main.js
node main.js
```

CommonJS local, sin instalar dependencias npm. Los dos primeros comandos verifican sintaxis, no ejecución. El bosquejo top-down puede tener colaboradores pendientes.

Resultado esperado:

```text
Valor 3: [1, 4)
Insertar 4 en indice: 4
```

Esta guía se consulta, no se mecanografía.
