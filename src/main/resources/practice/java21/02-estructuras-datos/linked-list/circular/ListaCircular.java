// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ListaCircular.java MainListaCircular.java
// Ejecutar: java -cp . codetrace.practica.estructuras.listacircular.MainListaCircular

package codetrace.practica.estructuras.listacircular;

import java.util.ArrayList;
import java.util.List;

/**
 * Lista simplemente enlazada circular, sin nodo terminal null.
 * tail.siguiente apunta siempre al primero si la lista no está vacía.
 * Insertar al final O(1), rotar el primero al final O(1);
 * recorrer completo O(n) limitando la visita por cantidad.
 */
public final class ListaCircular<T> {
    // Almacena un valor y su enlace al sucesor del ciclo.
    private static final class Nodo<E> {
        E valor; Nodo<E> siguiente;
        // Inicializa un nodo todavía aislado.
        Nodo(E valor) { this.valor = valor; }
    }
    private Nodo<T> ultimo;
    private int cantidad;
    // Inserta un nuevo último nodo conservando el enlace de regreso al primero.
    public void agregar(T valor) {
        Nodo<T> n = new Nodo<>(valor);
        // El primer nodo forma por sí solo un ciclo cerrado.
        if (ultimo == null) n.siguiente = n;
        else { n.siguiente = ultimo.siguiente; ultimo.siguiente = n; }
        ultimo = n; cantidad++;
    }
    // Desplaza el inicio lógico cambiando el último, sin mover nodos.
    public void rotar() {
        if (ultimo != null) ultimo = ultimo.siguiente;
    }
    // Enumera exactamente una vuelta del ciclo desde el primero lógico.
    public List<T> valores() {
        var r = new ArrayList<T>();
        if (ultimo == null) return r;
        Nodo<T> actual = ultimo.siguiente;
        // Limita la visita por ocupación porque no hay enlace terminal nulo.
        for (int i = 0; i < cantidad; i++) {
            r.add(actual.valor);
            actual = actual.siguiente;
        }
        return r;
    }
}

// Salida esperada:
//   Turnos: [Luis, Mia, Ana]
