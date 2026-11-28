// El proxy controla el acceso antes de delegar al servicio real.
import { Inventario } from "./inventario";
export class InventarioProtegido implements Inventario {
    constructor(private real: Inventario, private permitido: boolean) {}
    consultar(): number {
        if (!this.permitido) throw new Error("Acceso denegado");
        return this.real.consultar();
    }
}
