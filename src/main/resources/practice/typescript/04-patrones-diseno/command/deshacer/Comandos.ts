// CodeTrace | Referencia: TypeScript 5.9 / ES2022 / Node.js 24
// Compilar: tsc --strict --target ES2022 --module commonjs MainCommand.ts
// Ejecutar: node MainCommand.js
// Desde la carpeta del ejercicio, en una copia.

/**
 * Command encapsula una operación reversible.
 * Editor es el receptor, no la UI que dispara la petición.
 */
// Contrato de edición reversible: ejecutar una petición y deshacer su efecto.
export interface Comando{ejecutar():void;deshacer():void;}
// Receptor que mantiene el texto sin depender del historial.
export class Editor{
    texto="";
    // Aplica el cambio de contenido solicitado por el comando.
    agregar(p:string):void{this.texto+=p;}
}
// Comando concreto que encapsula la edición y conserva una instantánea anterior.
export class AgregarTexto implements Comando{
    private anterior:string|undefined;
    // Asocia la petición con su receptor y el fragmento que se añadirá.
    constructor(private readonly editor:Editor,private readonly parte:string){}
    // Guarda el estado previo antes de delegar la edición en el receptor.
    ejecutar():void{
        if(this.anterior!==undefined)throw Error("Ya ejecutado");
        this.anterior=this.editor.texto;
        this.editor.agregar(this.parte);
    }
    // Restaura la nota anterior y libera la instantánea para una ejecución posterior.
    deshacer():void{
        if(this.anterior===undefined)throw Error("Sin ejecución");
        this.editor.texto=this.anterior;
        this.anterior=undefined;
    }
}

// Salida esperada:
//   Hola
