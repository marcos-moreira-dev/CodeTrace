export interface Producto {
  id: string;
  nombre: string;
  categoria: string;
  precio: number;
  stock: number;
  imagen: string;
}
export const productos: Producto[] = [
  { id: 'H01', nombre: 'Taladro compacto', categoria: 'Eléctricas', precio: 58, stock: 6, imagen: 'recursos/taladro.svg' },
  { id: 'H02', nombre: 'Martillo de acero', categoria: 'Manuales', precio: 12, stock: 18, imagen: 'recursos/martillo.svg' },
  { id: 'H03', nombre: 'Llave ajustable', categoria: 'Manuales', precio: 9.5, stock: 0, imagen: 'recursos/llave.svg' },
  { id: 'H04', nombre: 'Cinta métrica', categoria: 'Medición', precio: 7, stock: 9, imagen: 'recursos/cinta.svg' },
];
export function buscar(texto: string, categoria: string, disponibles: boolean): Producto[] {
  const q = texto.trim().toLowerCase();
  return productos.filter(p =>
    p.nombre.toLowerCase().includes(q) &&
    (categoria === 'Todas' || p.categoria === categoria) &&
    (!disponibles || p.stock > 0)
  );
}
