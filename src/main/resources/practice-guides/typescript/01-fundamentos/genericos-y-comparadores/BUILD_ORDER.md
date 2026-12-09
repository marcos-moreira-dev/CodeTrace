# Genéricos y comparadores — TypeScript 5.9

## Concepto

Comparador<T> recibe dos valores de T y devuelve un número. ordenar crea una copia superficial del arreglo antes de ordenar; los objetos siguen compartidos.

## Bottom-up

1. `genericos_y_comparadores.ts`: declarar Comparador<T> y Producto.
2. Implementar ordenar con copia y sort.
3. Definir los datos y el comparador por precio e identificador.

## Top-down

1. Bosquejar la llamada de ordenación en `genericos_y_comparadores.ts` y predecir C,A,B.
2. Deducir los tipos Producto y Comparador<T>.
3. Completar ordenar y el comparador.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist genericos_y_comparadores.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
Productos en orden C, A, B; el arreglo original permanece en orden B, A, C.
```

## Reto

Añadir una comprobación del orden original en una copia.
