export interface Cliente {
  id: number;
  nombre: string;
  correo: string;
  telefono: string;
}
export type DatosCliente = Omit<Cliente, 'id'>;
export const iniciales: Cliente[] = [
  { id: 1, nombre: 'Construcciones Delta', correo: 'delta@example.test', telefono: '0990000001' },
  { id: 2, nombre: 'Taller Roble', correo: 'taller@example.test', telefono: '0990000002' },
  { id: 3, nombre: 'Servicios Norte', correo: 'norte@example.test', telefono: '0990000003' },
];
export function correoDuplicado(lista: Cliente[], correo: string, id: number | null): boolean {
  return lista.some(c => c.id !== id && c.correo.toLowerCase() === correo.trim().toLowerCase());
}
