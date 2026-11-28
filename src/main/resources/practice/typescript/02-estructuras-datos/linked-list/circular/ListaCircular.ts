// CodeTrace | Referencia: TypeScript 5.9 / ES2022 / Node.js 24
// Compilar: tsc --strict --target ES2022 --module commonjs MainListaCircular.ts
// Ejecutar: node MainListaCircular.js
// Comandos desde la carpeta del ejercicio, en una copia.

/** Lista circular simple: tail.next enlaza con head; no hay null terminal. */
// Cada nodo contiene un valor; inicialmente forma un anillo de un solo elemento.
class Nodo<T> {
    siguiente: Nodo<T>;
    constructor(readonly valor:T){this.siguiente=this;}
}
export class ListaCircular<T> {
    private ultimo:Nodo<T>|null=null;
    private cantidad=0;
    // Inserta al final en O(1) conservando la conexión del último con la cabeza.
    agregar(valor:T):void {
        const n=new Nodo(valor);
        if(this.ultimo) {
            n.siguiente=this.ultimo.siguiente;
            this.ultimo.siguiente=n;
        }
        this.ultimo=n;
        this.cantidad++;
    }
    // Cambia el inicio lógico del anillo en O(1), sin mover datos.
    rotar():void {if(this.ultimo)this.ultimo=this.ultimo.siguiente;}
    // Recorre una sola vuelta usando la cantidad de nodos como límite.
    valores():T[] {
        const resultado:T[]=[];
        if(!this.ultimo)return resultado;
        let actual=this.ultimo.siguiente;
        for(let i=0;i<this.cantidad;i++){resultado.push(actual.valor);actual=actual.siguiente;}
        return resultado;
    }
}

// Salida esperada:
//   [ 'Luis', 'Mia', 'Ana' ]
