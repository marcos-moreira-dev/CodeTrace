// Cada estado define su propia transición.
export interface Estado { nombre: string; atender(): Estado; }
export class Pendiente implements Estado {
    nombre = "Pendiente";
    atender(): Estado { return new Atendido(); }
}
class Atendido implements Estado {
    nombre = "Atendido";
    atender(): Estado { return this; }
}
