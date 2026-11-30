// Los medios pueden variar sin modificar los tipos de aviso.
export interface Medio { enviar(texto: string): void; }
export class Consola implements Medio {
    enviar(texto: string): void { console.log(texto); }
}
export class Registro implements Medio {
    enviar(texto: string): void { console.log(`[REGISTRO] ${texto}`); }
}
