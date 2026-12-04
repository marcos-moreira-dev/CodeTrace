export interface Solicitud {
  id: string;
  equipo: string;
  estado: string;
  fecha: string;
  historial: string[];
  documento: string;
}
export function encontrar(lista: Solicitud[], id: string): Solicitud | undefined {
  return lista.find(s => s.id === id);
}
