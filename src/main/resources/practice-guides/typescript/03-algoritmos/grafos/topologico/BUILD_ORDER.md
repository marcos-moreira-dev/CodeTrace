# Orden topológico de Kahn — TypeScript 5.9

## Concepto

Una arista A→B significa que A debe preceder a B. Se cuentan grados de entrada, se procesan ceros y se detecta ciclo si faltan vértices. Puede existir más de un orden válido.

## Bottom-up

1. `kahn.ts` — Crear mapa grados; contar entradas; inicializar cola de ceros; reducir grados al procesar; detectar ciclo; construir fases.
2. En el mismo archivo o una copia temporal, comprobar: Comprobar que Fuentes precede a Compilar y que Pruebas y Empaquetar preceden a Desplegar.

## Top-down

1. `kahn.ts` — Partir del caso esperado: Comprobar que Fuentes precede a Compilar y que Pruebas y Empaquetar preceden a Desplegar.
2. Deducir entradas, salida y precondiciones; completar el algoritmo: Crear mapa grados; contar entradas; inicializar cola de ceros; reducir grados al procesar; detectar ciclo; construir fases.

Es una fuente autónoma; no es necesario crear archivos adicionales para la referencia.

## Híbrido y comprobación

Trabaja en una copia de esta unidad. Comprueba primero un caso pequeño y luego el caso original. Con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist kahn.ts
node dist/kahn.js
```

Verifica también las aserciones presentes en la referencia.

Resultado esperado:

```text
Orden permitido: [ 'Fuentes', 'Compilar', 'Pruebas', 'Empaquetar', 'Desplegar' ]
```

## Reto

Intercambiar el orden de vecinos y comprobar otra ordenación válida; añadir ciclo en una copia.

Esta guía se consulta, no se mecanografía.
