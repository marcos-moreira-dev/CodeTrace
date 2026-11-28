// CodeTrace | Referencia: JavaScript ES2022 / Node.js 24
// Ejecutar: node main.js
// Comandos desde la carpeta del ejercicio, en una copia.

/** Lista circular simple: último.siguiente apunta al primero. */
// El nodo aislado se enlaza consigo mismo y ya satisface la invariante circular.
class Nodo{constructor(valor){this.valor=valor;this.siguiente=this;}}
class ListaCircular{
    // La lista vacía se representa sin último nodo.
    constructor(){this.ultimo=null;this.cantidad=0;}
    // Inserta al final en O(1) manteniendo el enlace del último con la cabeza.
    agregar(valor){
        const n=new Nodo(valor);
        if(this.ultimo){
            n.siguiente=this.ultimo.siguiente;
            this.ultimo.siguiente=n;
        }
        this.ultimo=n;this.cantidad++;
    }
    // Avanza el inicio lógico del anillo sin copiar datos.
    rotar(){if(this.ultimo)this.ultimo=this.ultimo.siguiente;}
    // Recorre exactamente la cantidad de nodos para evitar vueltas infinitas.
    valores(){
        const r=[];
        if(!this.ultimo)return r;
        let n=this.ultimo.siguiente;
        for(let i=0;i<this.cantidad;i++){r.push(n.valor);n=n.siguiente;}
        return r;
    }
}
module.exports={ListaCircular};

// Salida esperada:
//   [ 'Luis', 'Mia', 'Ana' ]
