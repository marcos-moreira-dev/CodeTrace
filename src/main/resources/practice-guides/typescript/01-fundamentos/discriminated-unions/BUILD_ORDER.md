# Uniones discriminadas y exhaustividad — TypeScript 5.9

## Concepto

Estado tiene tres variantes discriminadas por tipo. switch permite estrechar el tipo; never comprueba exhaustividad durante la compilación, no valida entradas externas en ejecución.

## Bottom-up

1. `discriminated_unions.ts`: declarar las tres variantes de Estado.
2. En el mismo archivo, definir describir y sus tres casos; añadir default con never.
3. Completar la llamada de ejemplo.

## Top-down

1. Bosquejar en `discriminated_unions.ts` el mensaje esperado para reporte.pdf.
2. Identificar los tres estados y sus atributos; declarar Estado.
3. Completar describir con switch y never; ejecutar el ejemplo.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist discriminated_unions.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
Archivo: reporte.pdf
```

## Reto

En una copia añade un cuarto estado sin actualizar switch y observa el error de compilación.

## Diagrama explicativo

![Flujo conceptual](narrowing.svg)
