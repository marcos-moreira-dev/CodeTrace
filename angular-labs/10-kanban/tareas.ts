export type Estado = 'Recibido' | 'En reparación' | 'Entregado';
export interface Trabajo { id: string; equipo: string; detalle: string; estado: Estado; }
export const estados: Estado[] = ['Recibido', 'En reparación', 'Entregado'];
export const iniciales: Trabajo[] = [
  { id: 'R01', equipo: 'Portátil', detalle: 'Diagnóstico de arranque', estado: 'Recibido' },
  { id: 'R02', equipo: 'Impresora', detalle: 'Mantenimiento preventivo', estado: 'Recibido' },
  { id: 'R03', equipo: 'Monitor', detalle: 'Revisión de alimentación', estado: 'En reparación' },
  { id: 'R04', equipo: 'PC de escritorio', detalle: 'Limpieza interna', estado: 'Entregado' },
];
export function mover(lista: Trabajo[], id: string, estado: Estado): Trabajo[] {
  return lista.map(t => t.id === id ? { ...t, estado } : t);
}
