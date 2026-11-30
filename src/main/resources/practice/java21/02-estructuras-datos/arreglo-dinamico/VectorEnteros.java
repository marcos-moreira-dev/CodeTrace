// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . VectorEnteros.java MainVector.java
// Ejecutar: java -cp . codetrace.practica.vector.MainVector

package codetrace.practica.vector;

import java.util.Arrays;

/**
 * Arreglo dinámico especializado en int para visualizar crecimiento.
 *
 * <p>El tamaño lógico es diferente a la capacidad reservada. Cuando no
 * queda espacio, se duplica la capacidad y se copian los valores previos.
 * agregar es O(1) amortizado, aunque una operación de redimensionamiento
 * individual cuesta O(n). acceder por índice cuesta O(1).
 */
public final class VectorEnteros {
    private int[] almacenamiento = new int[2];
    private int cantidad;

    // Anexa al final lógico, duplicando el almacenamiento si se agota la capacidad.
    public void agregar(int valor) {
        if (cantidad == almacenamiento.length)
            almacenamiento = Arrays.copyOf(almacenamiento, almacenamiento.length * 2);
        almacenamiento[cantidad++] = valor;
    }

    // Consulta un índice del rango ocupado, no de toda la memoria reservada.
    public int obtener(int indice) {
        if (indice < 0 || indice >= cantidad) throw new IndexOutOfBoundsException(indice);
        return almacenamiento[indice];
    }

    // Devuelve la cantidad de elementos realmente almacenados.
    public int tamaño() { return cantidad; }
    // Devuelve el número de celdas reservadas antes de otra ampliación.
    public int capacidad() { return almacenamiento.length; }
}

// Salida esperada:
//   Elementos: 6
//   Capacidad: 8
//   Tercero: 30
