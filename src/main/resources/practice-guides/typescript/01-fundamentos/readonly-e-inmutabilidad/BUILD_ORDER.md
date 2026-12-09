# Readonly e inmutabilidad — TypeScript 5.9

## Concepto

Readonly impide escrituras en el sistema de tipos, pero no congela objetos en JavaScript. trasladar devuelve un objeto nuevo.

## Bottom-up

1. `readonly_e_inmutabilidad.ts`: definir Punto.
2. Implementar trasladar sin modificar p.
3. Crear el punto inicial y mostrar ambos valores.

## Top-down

1. Bosquejar en `readonly_e_inmutabilidad.ts` una traslación de (5,10) a (7,7).
2. Definir el contrato de Punto y trasladar.
3. Completar la implementación y comparar ambos objetos.

Son pasos internos de escritura o estudio; no se crean clases ni archivos adicionales. Los bocetos pueden estar incompletos hasta definir los tipos y funciones necesarios.

## Híbrido y comprobación

Trabaja en una copia de esta carpeta con TypeScript 5.9 y Node.js 24. Compila con:

```powershell
tsc --strict --target ES2022 --module commonjs --moduleDetection force --outDir dist readonly_e_inmutabilidad.ts
```

Ejecuta los JavaScript emitidos en dist con Node según la salida descrita. Si el archivo no tiene llamada propia, basta comprobar tipos o añadir un cliente temporal en una copia.

Resultado esperado:

```text
{ x: 5, y: 10 } { x: 7, y: 7 }
```

## Reto

En una copia, intentar modificar Punto y distinguir el error de tipos de Object.freeze.
