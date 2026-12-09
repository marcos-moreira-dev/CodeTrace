# Promesas y async/await — TypeScript 5.9

## Concepto

Una función async devuelve Promise; throw produce rechazo. await suspende la continuación lógica. No hay red ni espera artificial.

## Bottom-up

1. `promesas_async.ts`: definir calcularTotal y validar el importe.
2. Definir main con try, await y catch.
3. Invocar main con void.

## Top-down

1. Bosquejar main y el resultado de calcularTotal(20) en `promesas_async.ts`.
2. Deducir Promise<number> y el tratamiento del rechazo.
3. Implementar calcularTotal, completar main e invocarlo.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist promesas_async.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
Total: 23 (la representación de punto flotante puede mostrar 23 o 23.0 según el contexto).
```

## Reto

Probar importe negativo en una copia. El rechazo es una alternativa; el cliente original usa 20.

## Diagrama explicativo

![Flujo conceptual](promesa.svg)
