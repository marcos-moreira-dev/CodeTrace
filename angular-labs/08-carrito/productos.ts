export interface Producto { id: string; nombre: string; centavos: number; }
export interface Linea { producto: Producto; cantidad: number; }
export const productos: Producto[] = [
  { id: 'tarta', nombre: 'Tarta de frutos rojos', centavos: 2400 },
  { id: 'croissant', nombre: 'Croissant de almendra', centavos: 400 },
  { id: 'caja', nombre: 'Caja de celebración', centavos: 1600 },
];
export function cambiarCantidad(lineas: Linea[], producto: Producto, delta: number): Linea[] {
  const anterior = lineas.find(l => l.producto.id === producto.id)?.cantidad ?? 0;
  const cantidad = Math.max(0, Math.min(20, anterior + delta));
  const resto = lineas.filter(l => l.producto.id !== producto.id);
  return cantidad ? [...resto, { producto, cantidad }] : resto;
}
export function total(lineas: Linea[]): number {
  return lineas.reduce((s, l) => s + l.producto.centavos * l.cantidad, 0);
}
export function usd(centavos: number): string { return '$' + (centavos / 100).toFixed(2); }
