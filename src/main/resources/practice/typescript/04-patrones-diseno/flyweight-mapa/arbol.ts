// Las coordenadas son estado extrínseco: pertenecen a cada árbol.
import { TipoArbol } from "./tipo";
export class Arbol {
    constructor(readonly x: number, readonly y: number, readonly tipo: TipoArbol) {}
}
