// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ListaSimple.java MainListaSimple.java
// Ejecutar: java -cp . MainListaSimple
// Sin main: es una clase o interfaz para compilar y reutilizar.

// Lista genérica con almacenamiento por nodos e inserción en cabeza en O(1).
public final class ListaSimple<T> {
    // Representa un valor y el enlace unidireccional al siguiente elemento.
    private static final class Nodo<E> {
        E dato;
        Nodo<E> siguiente;
        // Inicializa un nodo todavía no conectado.
        Nodo(E dato) { this.dato = dato; }
    }

    private Nodo<T> primero;
    private int cantidad;

    // Enlaza el nuevo nodo antes de la cabeza anterior sin desplazar los datos.
    public void insertarInicio(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = primero;
        primero = nuevo;
        cantidad++;
    }

    // Devuelve la cantidad de nodos almacenados.
    public int size() {
        return cantidad;
    }
}

// Salida esperada:
//   Elementos insertados: 3
