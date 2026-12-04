export type Estado = 'Recibida' | 'En laboratorio' | 'Lista';
export interface Orden {
  id: string;
  cliente: string;
  servicio: string;
  estado: Estado;
  fecha: string;
}
export const ordenes: Orden[] = [
  { id: 'OL-104', cliente: 'Cliente A', servicio: 'Montaje de lentes', estado: 'Recibida', fecha: '2026-11-28' },
  { id: 'OL-105', cliente: 'Cliente B', servicio: 'Ajuste de montura', estado: 'En laboratorio', fecha: '2026-11-29' },
  { id: 'OL-106', cliente: 'Cliente C', servicio: 'Lentes progresivos', estado: 'Lista', fecha: '2026-11-30' },
];
export function actualizar(lista: Orden[], id: string, estado: Estado): Orden[] {
  return lista.map(o => o.id === id ? { ...o, estado } : o);
}
