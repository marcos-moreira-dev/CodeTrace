# Pila LIFO — TypeScript 5.9

## Concepto

Arreglo con push/pop. desapilar devuelve T | undefined; el valor puede ser ambiguo si T admite undefined.

## Bottom-up

1. `pila.ts` — Pila<T>, apilar, desapilar y size.
2. `MainPila.ts` — Apilar A,B,C, extraer C,B y verificar tamaño uno.

## Top-down

1. `MainPila.ts` — Bosquejar el cliente y resultado: Apilar A,B,C, extraer C,B y verificar tamaño uno.
2. `pila.ts` — Definir e implementar el contrato requerido: Pila<T>, apilar, desapilar y size.
3. `MainPila.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist pila.ts MainPila.ts
node dist/MainPila.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Pila correcta
```

## Reto

Retirar A y comprobar undefined al vaciar.

Esta guía se consulta, no se mecanografía.
