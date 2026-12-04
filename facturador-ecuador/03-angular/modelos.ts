export interface Producto {
  id: number;
  codigo: string;
  descripcion: string;
  precio: number;
}
export interface Cliente {
  id: number;
  identificacion: string;
  nombre: string;
}
export interface DetalleSolicitud {
  productoId: number;
  cantidad: string;
  descuento: string;
}
export interface Solicitud {
  fecha: string;
  detalles: DetalleSolicitud[];
}
export interface BorradorSolicitud extends Solicitud {
  clienteId: number;
  version?: number;
}
export interface Totales {
  bruto: number;
  descuento: number;
  base: number;
  impuesto: number;
  total: number;
}
export interface VistaPrevia {
  ambiente: 'SIMULACION';
  fecha: string;
  totales: Totales;
}
export interface Borrador extends Totales {
  id: number;
  clienteId: number;
  fecha: string;
  version: number;
  detalles: { productoId: number; cantidad: number; descuento: number; descripcion: string }[];
}

// El navegador conserva la entrada decimal como texto; no calcula los impuestos.
export function decimalValido(texto: string, escala: number): boolean {
  return new RegExp('^\\d{1,8}(\\.\\d{1,' + escala + '})?$').test(texto);
}
export function usd(importe: number): string {
  return new Intl.NumberFormat('en-US', { style: 'currency', currency: 'USD' }).format(importe);
}
