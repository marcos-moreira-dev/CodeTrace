// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . DequeEnlazado.java MainDeque.java
// Ejecutar: java -cp . codetrace.practica.estructuras.deque.MainDeque

package codetrace.practica.estructuras.deque;

import java.util.NoSuchElementException;

/**
 * Deque = double-ended queue: inserción y extracción en ambos extremos.
 * Cada nodo se enlaza hacia delante y atrás; las 4 operaciones O(1).
 * No equivale a Stack ni FIFO: permite ambos comportamientos.
 */
public final class DequeEnlazado<T> {
    // Mantiene referencias hacia ambos vecinos para modificar los extremos en O(1).
    private static final class Nodo<E> {
        E dato; Nodo<E> previo, siguiente;
        // Crea un elemento sin vecinos.
        Nodo(E dato) { this.dato = dato; }
    }
    private Nodo<T> primero, ultimo;
    private int cantidad;
    // Añade un nodo antes del primero y conserva los enlaces bidireccionales.
    public void insertarPrimero(T dato) {
        var n = new Nodo<>(dato);
        n.siguiente = primero;
        if (primero == null) ultimo = n; else primero.previo = n;
        primero = n; cantidad++;
    }
    // Anexa un nodo después del último y actualiza el extremo posterior.
    public void insertarUltimo(T dato) {
        var n = new Nodo<>(dato);
        n.previo = ultimo;
        if (ultimo == null) primero = n; else ultimo.siguiente = n;
        ultimo = n; cantidad++;
    }
    // Retira el extremo inicial y elimina la referencia hacia el nodo retirado.
    public T quitarPrimero() {
        if (primero == null) throw new NoSuchElementException("Deque vacío");
        T valor = primero.dato;
        primero = primero.siguiente;
        if (primero == null) ultimo = null; else primero.previo = null;
        cantidad--; return valor;
    }
    // Retira el extremo posterior y restablece el enlace final.
    public T quitarUltimo() {
        if (ultimo == null) throw new NoSuchElementException("Deque vacío");
        T valor = ultimo.dato;
        ultimo = ultimo.previo;
        if (ultimo == null) primero = null; else ultimo.siguiente = null;
        cantidad--; return valor;
    }
    // Devuelve la ocupación lógica de la doble cola.
    public int cantidad() { return cantidad; }
}

// Salida esperada:
//   Operaciones en ambos extremos OK
