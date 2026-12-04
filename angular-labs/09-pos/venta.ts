export interface Articulo { id: string; nombre: string; categoria: string; centavos: number; }
export interface Linea { articulo: Articulo; cantidad: number; }
export const articulos: Articulo[] = [
  { id: 'espresso', nombre: 'Espresso', categoria: 'Bebidas', centavos: 180 },
  { id: 'latte', nombre: 'Latte', categoria: 'Bebidas', centavos: 280 },
  { id: 'te', nombre: 'Té frío', categoria: 'Bebidas', centavos: 200 },
  { id: 'pan', nombre: 'Pan de queso', categoria: 'Comida', centavos: 160 },
  { id: 'sandwich', nombre: 'Sándwich', categoria: 'Comida', centavos: 390 },
  { id: 'brownie', nombre: 'Brownie', categoria: 'Comida', centavos: 220 },
];
export function agregar(lista: Linea[], articulo: Articulo): Linea[] {
  const existente = lista.find(l => l.articulo.id === articulo.id);
  return existente ? lista.map(l => l.articulo.id === articulo.id ?
    { ...l, cantidad: l.cantidad + 1 } : l) : [...lista, { articulo, cantidad: 1 }];
}
export function total(lista: Linea[]): number {
  return lista.reduce((s, l) => s + l.articulo.centavos * l.cantidad, 0);
}
export function usd(n: number): string { return '$' + (n / 100).toFixed(2); }
