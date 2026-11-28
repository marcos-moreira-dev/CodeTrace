// CodeTrace | Referencia: Kotlin 2.2 / JVM 21
// Compilar: kotlinc ListaCircular.kt MainListaCircular.kt -jvm-target 21 -include-runtime -d ejemplo.jar
// Ejecutar: java -jar ejemplo.jar
// Comandos desde la carpeta del ejercicio, en una copia.

/** Lista circular simple: tail.next vuelve al primer nodo. */
class ListaCircular<T>{
    // Cada nodo conserva su valor y el enlace al siguiente.
    private class Nodo<E>(val valor:E){var siguiente:Nodo<E>?=null}
    private var ultimo:Nodo<T>?=null
    private var cantidad=0
    // Conecta el nuevo último con la cabeza, o consigo mismo si el anillo estaba vacío.
    fun agregar(valor:T){
        val n=Nodo(valor)
        n.siguiente=ultimo?.siguiente?:n
        ultimo?.siguiente=n
        ultimo=n;cantidad++
    }
    // Desplaza el inicio lógico del anillo en O(1).
    fun rotar(){ultimo=ultimo?.siguiente}
    // El contador limita el recorrido a una vuelta completa.
    fun valores():List<T>{
        val r=mutableListOf<T>()
        var n=ultimo?.siguiente
        repeat(cantidad){r.add(n!!.valor);n=n!!.siguiente}
        return r
    }
}

// Salida esperada:
//   [Luis, Mia, Ana]
