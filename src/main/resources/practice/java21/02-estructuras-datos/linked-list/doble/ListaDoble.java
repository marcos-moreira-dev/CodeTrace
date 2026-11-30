// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ListaDoble.java MainListaDoble.java
// Ejecutar: java -cp . codetrace.practica.estructuras.listadoble.MainListaDoble

package codetrace.practica.estructuras.listadoble;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Lista doblemente enlazada: cada nodo posee anterior y siguiente.
 * Insertar en ambos extremos O(1); recorrer O(n), memoria O(n).
 * La complejidad no presupone acceso por índice O(1).
 */
public final class ListaDoble<T> {
    // Conserva un valor y referencias a ambos vecinos de la lista lineal.
    private static final class Nodo<E> {
        E valor;
        Nodo<E> anterior, siguiente;
        // Inicializa un nodo aislado.
        Nodo(E valor) { this.valor = valor; }
    }
    private Nodo<T> primero, ultimo;
    private int cantidad;

    // Inserta en cabeza actualizando el enlace anterior del antiguo primero.
    public void agregarPrimero(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.siguiente = primero;
        if (primero == null) ultimo = nuevo;
        else primero.anterior = nuevo;
        primero = nuevo;
        cantidad++;
    }
    // Anexa al final usando la referencia directa al último.
    public void agregarUltimo(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.anterior = ultimo;
        if (ultimo == null) primero = nuevo;
        else ultimo.siguiente = nuevo;
        ultimo = nuevo;
        cantidad++;
    }
    // Retira el último nodo en tiempo constante mediante su enlace al predecesor.
    public T quitarUltimo() {
        if (ultimo == null) throw new NoSuchElementException("Lista vacía");
        T valor = ultimo.valor;
        ultimo = ultimo.anterior;
        if (ultimo == null) primero = null;
        else ultimo.siguiente = null;
        cantidad--;
        return valor;
    }
    // Consulta la ocupación sin recorrer la lista.
    public int cantidad() { return cantidad; }
    // Enumera desde la cabeza hasta el enlace nulo final.
    public List<T> adelante() {
        var salida = new ArrayList<T>();
        for (Nodo<T> n = primero; n != null; n = n.siguiente) salida.add(n.valor);
        return salida;
    }
    // Enumera desde la cola hacia la cabeza.
    public List<T> atras() {
        var salida = new ArrayList<T>();
        for (Nodo<T> n = ultimo; n != null; n = n.anterior) salida.add(n.valor);
        return salida;
    }
}

// Salida esperada:
//   Adelante: [Z, A]
//   Atrás: [A, Z]
