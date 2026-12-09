# Lista simple — TypeScript 5.9

## Concepto

Insertar al inicio cambia la cabeza sin desplazar nodos. La implementación no ofrece recorrido, contador ni acceso indexado.

## Bottom-up

1. `lista_simple.ts` — Nodo<T>, primero e insertarInicio.
2. `MainListaSimple.ts` — Insertar A y B; imprimir el mensaje del cliente.

## Top-down

1. `MainListaSimple.ts` — Bosquejar el cliente y resultado: Insertar A y B; imprimir el mensaje del cliente.
2. `lista_simple.ts` — Definir e implementar el contrato requerido: Nodo<T>, primero e insertarInicio.
3. `MainListaSimple.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist lista_simple.ts MainListaSimple.ts
node dist/MainListaSimple.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Lista con dos nodos insertados
```

## Reto

El mensaje no inspecciona los enlaces; dibujar el resultado B→A→null y comprobarlo con instrumentación temporal.

Esta guía se consulta, no se mecanografía.
