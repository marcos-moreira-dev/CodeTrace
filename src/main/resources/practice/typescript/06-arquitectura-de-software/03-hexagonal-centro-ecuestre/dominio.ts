// La entidad representa la reserva sin importar ninguna infraestructura.

export type Reserva = Readonly<{ caballo: string; turno: number }>;
export function valida(r: Reserva): boolean { return r.caballo.length > 0 && Number.isInteger(r.turno) && r.turno > 0; }
