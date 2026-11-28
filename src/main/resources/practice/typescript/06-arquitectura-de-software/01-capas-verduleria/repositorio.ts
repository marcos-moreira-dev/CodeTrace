// La capa de persistencia proporciona acceso a los productos en memoria.

import { Producto } from "./producto";
export class Repositorio {
    private datos = new Map<string, Producto>();
    guardar(p: Producto): void { this.datos.set(p.nombre, p); }
    buscar(nombre: string): Producto {
        const p = this.datos.get(nombre);
        if (!p) throw new Error("Producto desconocido");
        return p;
    }
}
