// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ListaDobleCircular.java MainListaDobleCircular.java
// Ejecutar: java -cp . codetrace.practica.estructuras.listadoblecircular.MainListaDobleCircular

package codetrace.practica.estructuras.listadoblecircular;

import java.util.ArrayList;
import java.util.List;

/**
 * Lista DOBLE y CIRCULAR: first.prev == last y last.next == first.
 * Estructura mínima para estudiar enlaces bidireccionales y ciclos.
 * Inserción O(1); vista hacia delante/atrás O(n).
 */
public final class ListaDobleCircular<T> {
    // Mantiene ambos enlaces del ciclo para recorrerlo en sentidos opuestos.
    private static final class Nodo<E> {
        E valor; Nodo<E> siguiente, anterior;
        // Inicializa un valor antes de conectarlo a sus vecinos.
        Nodo(E valor) { this.valor = valor; }
    }
    private Nodo<T> ultimo;
    private int cantidad;
    // Inserta entre el último y el primero conservando los enlaces bidireccionales.
    public void agregar(T valor) {
        Nodo<T> n = new Nodo<>(valor);
        // El único nodo se referencia a sí mismo como sucesor y predecesor.
        if (ultimo == null) {
            n.siguiente = n; n.anterior = n;
        } else {
            Nodo<T> primero = ultimo.siguiente;
            n.anterior = ultimo; n.siguiente = primero;
            ultimo.siguiente = n; primero.anterior = n;
        }
        ultimo = n; cantidad++;
    }
    // Recorre una vuelta desde el primero siguiendo sucesores.
    public List<T> adelante() {
        var r = new ArrayList<T>();
        if (ultimo == null) return r;
        var actual = ultimo.siguiente;
        for (int i=0;i<cantidad;i++,actual=actual.siguiente) r.add(actual.valor);
        return r;
    }
    // Recorre una vuelta desde el último siguiendo predecesores.
    public List<T> atras() {
        var r = new ArrayList<T>();
        if (ultimo == null) return r;
        var actual = ultimo;
        for (int i=0;i<cantidad;i++,actual=actual.anterior) r.add(actual.valor);
        return r;
    }
}

// Salida esperada:
//   [2, 3, 5] / [5, 3, 2]
