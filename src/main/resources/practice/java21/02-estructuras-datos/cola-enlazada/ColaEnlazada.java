// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar en COPIA desde java21: javac --release 21 -encoding UTF-8 -d "$env:TEMP\ct-practice" (Get-ChildItem -Recurse -Filter *.java).FullName
// Ejecutar: desde el cliente Main... de la misma carpeta

package codetrace.practica.estructuras.colaenlazada;

import java.util.NoSuchElementException;

/**
 * Cola FIFO mediante referencias y nodos, sin capacidad fija.
 * El último nodo enlaza la siguiente inserción; el primero se retira.
 * Ambos extremos se modifican en O(1), memoria O(n).
 */
public final class ColaEnlazada<T> {
    private static final class Nodo<E> {
        E dato;
        Nodo<E> siguiente;

        Nodo(E dato) {
            this.dato = dato;
        }
    }
    private Nodo<T> primero;
    private Nodo<T> ultimo;
    private int cantidad;
    public void encolar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (ultimo == null) {
            primero = nuevo;
        } else {
            ultimo.siguiente = nuevo;
        }
        ultimo = nuevo;
        cantidad++;
    }
    public T desencolar() {
        if (primero == null) throw new NoSuchElementException("Cola vacía");
        T dato = primero.dato;
        primero = primero.siguiente;
        if (primero == null) ultimo = null;
        cantidad--;
        return dato;
    }
    public int cantidad() { return cantidad; }
}

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   $out=Join-Path $env:TEMP "ct-practica-java"
 *   New-Item -ItemType Directory -Force -Path $out | Out-Null
 *   javac --release 21 -encoding UTF-8 -d $out (Get-ChildItem -Recurse -Filter *.java).FullName
 *   java -cp $out codetrace.practica.estructuras.colaenlazada.MainColaEnlazada
 * Nota: ColaEnlazada.java es un componente; la salida corresponde al cliente MainColaEnlazada.java.
 * Salida esperada:
 *   FIFO enlazada OK
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
