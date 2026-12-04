export interface Venta {
  fecha: string;
  sucursal: string;
  unidades: number;
  importe: number;
}
export const ventas: Venta[] = [
  { fecha: '2026-11-01', sucursal: 'Norte', unidades: 8, importe: 180 },
  { fecha: '2026-11-03', sucursal: 'Sur', unidades: 5, importe: 125 },
  { fecha: '2026-11-05', sucursal: 'Norte', unidades: 12, importe: 300 },
  { fecha: '2026-11-08', sucursal: 'Sur', unidades: 3, importe: 75 },
];
export function filtrar(sucursal: string, desde: string, hasta: string): Venta[] {
  return ventas.filter(v => (sucursal === 'Todas' || v.sucursal === sucursal) &&
    (!desde || v.fecha >= desde) && (!hasta || v.fecha <= hasta));
}
export function csv(lista: Venta[]): string {
  // Se exportan solo fechas, sucursales fijas y números; no hay texto libre del usuario.
  return ['fecha,sucursal,unidades,importe', ...lista.map(v =>
    [v.fecha, v.sucursal, v.unidades, v.importe.toFixed(2)].join(',')
  )].join('\n');
}
