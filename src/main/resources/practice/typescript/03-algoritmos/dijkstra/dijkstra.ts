// CodeTrace | Referencia: TypeScript, Dijkstra didáctico O(V²)
// Compilar: npx tsc --target ES2022 dijkstra.ts
type Arista = { destino: number; costo: number };
function dijkstra(grafo: Arista[][], inicio: number): number[] {
    if (!Number.isInteger(inicio) || inicio < 0 || inicio >= grafo.length) {
        throw new Error("Origen inválido");
    }
    for (const vecinos of grafo) {
        for (const arista of vecinos) {
            if (!Number.isFinite(arista.costo) || arista.costo < 0) {
                throw new Error("Peso inválido");
            }
            if (!Number.isInteger(arista.destino) || arista.destino < 0 || arista.destino >= grafo.length) {
                throw new Error("Destino inválido");
            }
        }
    }
    const distancia = Array<number>(grafo.length).fill(Infinity);
    const visitado = Array<boolean>(grafo.length).fill(false);
    distancia[inicio] = 0;
    for (let paso = 0; paso < grafo.length; paso++) {
        let mejor = -1;
        for (let i = 0; i < grafo.length; i++) {
            if (!visitado[i] && (mejor === -1 || distancia[i] < distancia[mejor])) {
                mejor = i;
            }
        }
        if (mejor === -1 || distancia[mejor] === Infinity) break;
        visitado[mejor] = true;
        for (const arista of grafo[mejor]) {
            distancia[arista.destino] = Math.min(
                distancia[arista.destino], distancia[mejor] + arista.costo);
        }
    }
    return distancia;
}
console.log(dijkstra([[{ destino: 1, costo: 2 }], []], 0));
let rechazado = false;
try {
    dijkstra([[], [{ destino: 0, costo: -1 }]], 0);
} catch (error) {
    rechazado = error instanceof Error && error.message === "Peso inválido";
}
if (!rechazado) throw new Error("No validó el componente aislado");

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   tsc --strict --target ES2022 --module commonjs --outDir "$env:TEMP\ct-ejemplo-ts" .\03-algoritmos\dijkstra\dijkstra.ts
 *   node "$env:TEMP\ct-ejemplo-ts\dijkstra.js"
 * Salida esperada:
 *   [ 0, 2 ]
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
