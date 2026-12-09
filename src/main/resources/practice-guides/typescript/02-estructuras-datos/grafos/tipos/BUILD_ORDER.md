# Tipos de grafos — TypeScript 5.9

## Concepto

Orientación y ponderación son independientes. Map de Map conserva un peso por pareja; en no dirigido guarda ambas direcciones. componentes usa BFS solo para no dirigidos.

## Bottom-up

1. `Grafo.ts` — Orientacion, Grafo, vertice, conectar, vecinos, vertices y componentes.
2. `MainTiposGrafo.ts` — Conectar A→B peso 4.5; construir red A-B-C y AISLADO.

## Top-down

1. `MainTiposGrafo.ts` — Bosquejar el cliente y resultado: Conectar A→B peso 4.5; construir red A-B-C y AISLADO.
2. `Grafo.ts` — Definir e implementar el contrato requerido: Orientacion, Grafo, vertice, conectar, vecinos, vertices y componentes.
3. `MainTiposGrafo.ts` — Completar la importación y comprobar el recorrido.

Los primeros bocetos pueden no compilar. Los tipos internos se conservan en su archivo real.

## Híbrido

1. Implementar una operación básica del módulo y probarla en una copia.
2. Completar las demás operaciones y el cliente.
3. Comprobar la salida y el reto.

## Comprobación

En una copia de esta carpeta, con TypeScript 5.9 y Node.js 24:

```powershell
tsc --strict --target ES2022 --module commonjs --outDir dist Grafo.ts MainTiposGrafo.ts
node dist/MainTiposGrafo.js
```

Salida esperada (el formato de arreglos puede variar):

```text
Arco A->B: Map(1) { 'B' => 4.5 }
Arco B->A: Map(0) {}
Componentes: 2
```

## Reto

Intentar componentes sobre un dirigido y distinguir conectividad.

Esta guía se consulta, no se mecanografía.
