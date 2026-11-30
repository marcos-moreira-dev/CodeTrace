// El servicio real y su proxy comparten el mismo contrato.
export interface Inventario { consultar(): number; }
export class InventarioReal implements Inventario {
    consultar(): number { return 12; }
}
