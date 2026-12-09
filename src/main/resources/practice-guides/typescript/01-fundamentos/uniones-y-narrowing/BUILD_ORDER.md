# Uniones y narrowing — TypeScript 5.9

## Concepto

Resultado contiene dos variantes discriminadas por clase. informar accede a campos distintos según esa propiedad, sin casts.

## Bottom-up

1. `uniones_y_narrowing.ts`: declarar las variantes ok y error.
2. Implementar informar mediante la comparación de clase.
3. Añadir ambas llamadas de ejemplo.

## Top-down

1. Bosquejar en `uniones_y_narrowing.ts` los dos mensajes.
2. Deducir los campos necesarios y declarar Resultado.
3. Completar informar y las llamadas.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist uniones_y_narrowing.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
Valor: 42
Error: Sin datos
```

## Reto

Intentar acceder a mensaje sin estrechar la unión en una copia.
