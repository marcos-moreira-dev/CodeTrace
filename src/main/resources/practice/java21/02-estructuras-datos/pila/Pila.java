// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Pila.java MainPila.java
// Ejecutar: java -cp . MainPila
// Sin main: es una clase o interfaz para compilar y reutilizar.

import java.util.NoSuchElementException;

// Pila genérica de capacidad fija cuyo extremo lógico coincide con la siguiente posición libre.
public final class Pila<T> {
    private final Object[] datos = new Object[16];
    private int cantidad;

    // Anexa un valor a la cima si queda capacidad.
    public void apilar(T valor) {
        if (cantidad == datos.length) throw new IllegalStateException("Llena");
        datos[cantidad++] = valor;
    }

    // Extrae el último valor insertado y libera su referencia para no retener objetos innecesariamente.
    @SuppressWarnings("unchecked")
    public T desapilar() {
        if (cantidad == 0) throw new NoSuchElementException();
        T valor = (T) datos[--cantidad];
        datos[cantidad] = null;
        return valor;
    }

    // Consulta cuántos valores permanecen apilados.
    public int size() {
        return cantidad;
    }
}

// Salida esperada:
//   LIFO comprobado
