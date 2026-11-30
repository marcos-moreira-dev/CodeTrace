// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ColaCircular.java MainColaCircular.java
// Ejecutar: java -cp . MainColaCircular

/**
 * Cliente: cola FIFO circular implementada sobre un arreglo fijo.
 *
 * <p>Las posiciones avanzan con módulo capacidad para reutilizar
 * celdas liberadas; la implementación no desplaza los elementos.
 * Encolar/desencolar O(1), memoria O(capacidad).
 * Una cola vacía y una llena son estados distintos que el contrato
 * debe distinguir mediante un contador de elementos.
 */
public final class MainColaCircular {
    // Llena la cola, libera una celda y comprueba su reutilización sin perder el orden FIFO.
    public static void main(String[] args) {
        ColaCircular cola = new ColaCircular(3);
        cola.encolar(10); cola.encolar(20); cola.encolar(30);
        if (cola.desencolar() != 10) throw new AssertionError();
        cola.encolar(40); // Prueba del índice que vuelve al comienzo.
        if (cola.desencolar() != 20 || cola.desencolar() != 30
                || cola.desencolar() != 40 || cola.cantidad() != 0)
            throw new AssertionError("No se conservó FIFO");
        System.out.println("FIFO y wrap-around verificados");
    }
}

/*
 * Salida esperada de consola:
 *   FIFO y wrap-around verificados
 * Se validan las extracciones 10, 20, 30, 40, pero solo se imprime esa línea.
 */

