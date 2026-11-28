// El dominio valida el stock sin conocer la persistencia o la interfaz.

export class Producto {
    constructor(readonly nombre: string, private stock: number) {}
    vender(cantidad: number): void {
        if (!Number.isInteger(cantidad) || cantidad <= 0 || cantidad > this.stock)
            throw new Error("Cantidad invalida");
        this.stock -= cantidad;
    }
    disponible(): number { return this.stock; }
}
