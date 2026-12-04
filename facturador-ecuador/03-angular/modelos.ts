export interface Producto {
  id: number;
  codigo: string;
  descripcion: string;
  precio: string;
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
  bruto: string;
  descuento: string;
  base: string;
  impuesto: string;
  total: string;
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
  detalles: { productoId: number; cantidad: string; descuento: string; descripcion: string }[];
}

// El navegador conserva la entrada decimal como texto; no calcula los impuestos.
export function decimalValido(texto: string, escala: number): boolean {
  return new RegExp('^\\d{1,8}(\\.\\d{1,' + escala + '})?$').test(texto);
}
// No convertir a Number: hasta los importes mayores que 2^53 conservan sus centavos.
export function usd(importe: string): string {
  if (!/^\d+(\.\d+)?$/.test(importe)) return 'Importe inválido';
  const [entero, decimales = ''] = importe.split('.');
  const grupos = entero.replace(/\B(?=(\d{3})+(?!\d))/g, ',');
  // Precio unitario puede tener hasta seis decimales; los totales llegan con dos.
  const fraccion = decimales.replace(/0+$/, '').padEnd(2, '0');
  return '$' + grupos + '.' + fraccion;
}
