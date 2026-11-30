// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ColaEnlazada.java MainColaEnlazada.java
// Ejecutar: java -cp . codetrace.practica.estructuras.colaenlazada.MainColaEnlazada

package codetrace.practica.estructuras.colaenlazada;

import java.util.NoSuchElementException;

/**
 * Cola FIFO mediante referencias y nodos, sin capacidad fija.
 * El último nodo enlaza la siguiente inserción; el primero se retira.
 * Ambos extremos se modifican en O(1), memoria O(n).
 */
public final class ColaEnlazada<T> {
    // Representa un elemento y su sucesor en la secuencia FIFO.
    private static final class Nodo<E> {
        E dato; Nodo<E> siguiente;
        // Inicializa un nodo aún no enlazado.
        Nodo(E dato) { this.dato = dato; }
    }
    private Nodo<T> primero, ultimo;
    private int cantidad;
    // Añade un nodo al extremo posterior en tiempo constante.
    public void encolar(T dato) {
        var n = new Nodo<>(dato);
        // La primera inserción establece ambos extremos de la cola.
        if (ultimo == null) primero = n;
        else ultimo.siguiente = n;
        ultimo = n; cantidad++;
    }
    // Retira el primer nodo y restaura el estado vacío si era el último.
    public T desencolar() {
        if (primero == null) throw new NoSuchElementException("Cola vacía");
        T dato = primero.dato;
        primero = primero.siguiente;
        if (primero == null) ultimo = null;
        cantidad--;
        return dato;
    }
    // Consulta el número de nodos de la cola.
    public int cantidad() { return cantidad; }
}

// Salida esperada:
//   FIFO enlazada OK
