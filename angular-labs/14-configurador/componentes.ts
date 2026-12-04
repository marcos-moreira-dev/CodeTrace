export interface Opcion {
  id: string;
  nombre: string;
  precio: number;
  plataforma?: 'AM5' | 'LGA1700';
}
export const procesadores: Opcion[] = [
  { id: 'a', nombre: 'CPU AM5 de ejemplo', precio: 220, plataforma: 'AM5' },
  { id: 'b', nombre: 'CPU LGA1700 de ejemplo', precio: 190, plataforma: 'LGA1700' },
];
export const placas: Opcion[] = [
  { id: 'm1', nombre: 'Placa AM5', precio: 140, plataforma: 'AM5' },
  { id: 'm2', nombre: 'Placa LGA1700', precio: 120, plataforma: 'LGA1700' },
];
export const memorias: Opcion[] = [
  { id: 'r1', nombre: '16 GB DDR5', precio: 55 },
  { id: 'r2', nombre: '32 GB DDR5', precio: 95 },
];
export function compatibles(cpu: Opcion, placa: Opcion): boolean {
  return cpu.plataforma === placa.plataforma;
}
export function precioTotal(...opciones: Opcion[]): number {
  return opciones.reduce((s, o) => s + o.precio, 0);
}
