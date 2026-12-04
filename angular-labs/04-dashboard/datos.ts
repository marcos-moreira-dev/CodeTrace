export interface Sucursal {
  nombre: string;
  ordenes: number;
  pendientes: number;
  entregadas: number;
}
export const sucursales: Sucursal[] = [
  { nombre: 'Norte', ordenes: 48, pendientes: 9, entregadas: 39 },
  { nombre: 'Centro', ordenes: 32, pendientes: 5, entregadas: 27 },
  { nombre: 'Sur', ordenes: 25, pendientes: 4, entregadas: 21 },
];
export function resumen(lista: Sucursal[]) {
  return {
    ordenes: lista.reduce((s, x) => s + x.ordenes, 0),
    pendientes: lista.reduce((s, x) => s + x.pendientes, 0),
    entregadas: lista.reduce((s, x) => s + x.entregadas, 0),
  };
}
