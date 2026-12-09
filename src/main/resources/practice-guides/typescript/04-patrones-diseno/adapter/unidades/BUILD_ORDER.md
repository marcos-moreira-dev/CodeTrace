# Adapter — TypeScript 5.9

## Concepto

El dominio requiere SensorCelsius; Legado devuelve Fahrenheit. Adaptador traduce la llamada mediante composición. La interfaz desaparece al emitir JS.

## Bottom-up

1. `adapter_unidades.ts` — Definir SensorCelsius, Legado y Adaptador; convertir (F-32)*5/9.
2. `MainAdapter.ts` — Crear Adaptador con Legado y comprobar leer()=25.

## Top-down

1. `MainAdapter.ts` — Bosquejar el uso y resultado: Crear Adaptador con Legado y comprobar leer()=25.
2. `adapter_unidades.ts` — Definir SensorCelsius, Legado y Adaptador; convertir (F-32)*5/9.
3. `MainAdapter.ts` — Completar las importaciones y comprobar.

Los primeros bocetos pueden no compilar. Las clases, interfaces y funciones internas permanecen en el archivo original.

## Híbrido

1. Reconstruir el contrato mínimo y un colaborador concreto.
2. Completar las otras responsabilidades y probar un caso pequeño.
3. Ejecutar el cliente completo y contrastar su comportamiento.

## Comprobación

Desde una copia de esta unidad, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist adapter_unidades.ts MainAdapter.ts
node dist/MainAdapter.js
```

Resultado esperado:

```text
Celsius: 25
```

## Reto

Distinguir proveedor, contrato y adaptador; probar 32 Fahrenheit en una copia.

Esta guía se consulta, no se mecanografía.
