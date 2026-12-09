# Composite — TypeScript 5.9

## Concepto

Archivo y Carpeta implementan bytes(); la carpeta agrega recursivamente los tamaños. Solo se rechaza el ciclo directo; se presupone un árbol acíclico. No consulta disco.

## Bottom-up

1. `Elementos.ts` — Definir Elemento, Archivo y Carpeta; implementar agregar y bytes.
2. `MainComposite.ts` — Construir proyecto/src con tamaños 120,80,20; sumar mediante Elemento.

## Top-down

1. `MainComposite.ts` — Bosquejar el uso y resultado: Construir proyecto/src con tamaños 120,80,20; sumar mediante Elemento.
2. `Elementos.ts` — Definir Elemento, Archivo y Carpeta; implementar agregar y bytes.
3. `MainComposite.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Elementos.ts MainComposite.ts
node dist/MainComposite.js
```

Resultado esperado:

```text
Bytes: 220
```

## Reto

Dibujar la jerarquía y explicar por qué un ciclo indirecto no está cubierto.

Esta guía se consulta, no se mecanografía.
