// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar en COPIA desde java21: javac --release 21 -encoding UTF-8 -d "$env:TEMP\ct-practice" (Get-ChildItem -Recurse -Filter *.java).FullName
// Ejecutar: desde el cliente Main... de la misma carpeta

package codetrace.practica.estructuras.listadoblecircular;

import java.util.ArrayList;
import java.util.List;

/**
 * Lista DOBLE y CIRCULAR: first.prev == last y last.next == first.
 * Estructura mínima para estudiar enlaces bidireccionales y ciclos.
 * Inserción O(1); vista hacia delante/atrás O(n).
 */
public final class ListaDobleCircular<T> {
    private static final class Nodo<E> {
        E valor;
        Nodo<E> siguiente;
        Nodo<E> anterior;

        Nodo(E valor) {
            this.valor = valor;
        }
    }
    private Nodo<T> ultimo;
    private int cantidad;
    public void agregar(T valor) {
        Nodo<T> n = new Nodo<>(valor);
        if (ultimo == null) {
            n.siguiente = n;
            n.anterior = n;
        } else {
            Nodo<T> primero = ultimo.siguiente;
            n.anterior = ultimo;
            n.siguiente = primero;
            ultimo.siguiente = n;
            primero.anterior = n;
        }
        ultimo = n;
        cantidad++;
    }
    public List<T> adelante() {
        var r = new ArrayList<T>();
        if (ultimo == null) return r;
        var actual = ultimo.siguiente;
        for (int i = 0; i < cantidad; i++) {
            r.add(actual.valor);
            actual = actual.siguiente;
        }
        return r;
    }
    public List<T> atras() {
        var r = new ArrayList<T>();
        if (ultimo == null) return r;
        var actual = ultimo;
        for (int i = 0; i < cantidad; i++) {
            r.add(actual.valor);
            actual = actual.anterior;
        }
        return r;
    }
}

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   $out=Join-Path $env:TEMP "ct-practica-java"
 *   New-Item -ItemType Directory -Force -Path $out | Out-Null
 *   javac --release 21 -encoding UTF-8 -d $out (Get-ChildItem -Recurse -Filter *.java).FullName
 *   java -cp $out codetrace.practica.estructuras.listadoblecircular.MainListaDobleCircular
 * Nota: ListaDobleCircular.java es un componente; la salida corresponde al cliente MainListaDobleCircular.java.
 * Salida esperada:
 *   [2, 3, 5] / [5, 3, 2]
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
