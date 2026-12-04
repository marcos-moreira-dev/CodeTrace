export interface Cita {
  id: number;
  dia: string;
  hora: string;
  nombre: string;
}
export const dias = ['2026-12-07', '2026-12-08', '2026-12-09', '2026-12-10', '2026-12-11'];
export const horas = ['09:00', '10:00', '11:00', '14:00', '15:00'];
export const iniciales: Cita[] = [
  { id: 1, dia: dias[0], hora: '10:00', nombre: 'Paciente A' },
  { id: 2, dia: dias[2], hora: '09:00', nombre: 'Paciente B' },
  { id: 3, dia: dias[4], hora: '14:00', nombre: 'Paciente C' },
];
export function disponible(lista: Cita[], dia: string, hora: string): boolean {
  return dias.includes(dia) && horas.includes(hora) && !lista.some(c => c.dia === dia && c.hora === hora);
}
