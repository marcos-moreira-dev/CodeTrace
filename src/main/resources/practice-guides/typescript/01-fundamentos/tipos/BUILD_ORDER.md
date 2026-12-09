# Interfaces y narrowing — TypeScript 5.9

## Concepto

interfaces.ts y narrowing.ts son independientes. La interfaz Producto es estructural; Resultado se discrimina por ok. El segundo archivo no tiene llamada propia.

## Bottom-up

1. `interfaces.ts`: definir Producto y subtotal; preparar libro y llamada.
2. `narrowing.ts`: definir las dos variantes de Resultado e implementar mostrar.

## Top-down

1. En `interfaces.ts`, bosquejar subtotal(libro,2)=24 y deducir el contrato.
2. En `narrowing.ts`, bosquejar resultados ok y error en una copia, deducir la unión y completar mostrar.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist interfaces.ts narrowing.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
interfaces.js: 24
narrowing.js: sin salida propia.
```

## Reto

Para narrowing, añadir llamadas temporales para ambas variantes en una copia.
