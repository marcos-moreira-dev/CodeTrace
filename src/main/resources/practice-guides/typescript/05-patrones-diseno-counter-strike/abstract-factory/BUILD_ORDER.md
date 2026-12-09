# Abstract Factory — TypeScript 5.9

## Concepto y papel en el integrador

FamiliaTema produce dos objetos de presentación coherentes con CLARO u OSCURO. Los contratos son estructurales; no se dibuja una interfaz real.

Es una demostración adicional; la partida principal no importa este módulo.

## Bottom-up

1. `FamiliasHud.ts` — EtiquetaMarcador, EtiquetaInventario, FamiliaHud y FamiliaTema.
2. `MainFamiliasHud.ts` — Crear ambos temas y mostrar etiqueta de puntos e inventario virtual.

## Top-down

1. `MainFamiliasHud.ts` — Bosquejar el resultado: Crear ambos temas y mostrar etiqueta de puntos e inventario virtual.
2. `FamiliasHud.ts` — Deducir el contrato e implementar: EtiquetaMarcador, EtiquetaInventario, FamiliaHud y FamiliaTema.
3. `MainFamiliasHud.ts` — Completar importación y verificar.

## Híbrido y comprobación

Reconstruye el módulo y verifica una operación antes de ejecutar el cliente. Desde una copia de esta subcarpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist FamiliasHud.ts MainFamiliasHud.ts
node dist/MainFamiliasHud.js
```

Resultado esperado:

```text
Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
```

## Reto

Cambiar un tema dentro de los literales admitidos.

Esta guía se consulta, no se mecanografía.
