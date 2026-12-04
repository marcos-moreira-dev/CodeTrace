export interface Concepto {
  nombre: string;
  cantidad: number;
  precio: number;
}
export function subtotal(c: Concepto): number {
  return Math.round(c.cantidad * c.precio * 100);
}
export function totalCentavos(conceptos: Concepto[]): number {
  return conceptos.reduce((total, c) => total + subtotal(c), 0);
}
export function usd(centavos: number): string {
  return '$' + (centavos / 100).toFixed(2);
}
