// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ColaCircular.java MainColaCircular.java
// Ejecutar: java -cp . MainColaCircular
// Sin main: es una clase o interfaz para compilar y reutilizar.

// Implementa FIFO en un arreglo fijo mediante dos índices circulares y un contador.
public final class ColaCircular {
    private final int[] datos;
    private int inicio;
    private int siguiente;
    private int cantidad;

    // Reserva capacidad positiva e inicializa la cola vacía.
    public ColaCircular(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("Capacidad inválida");
        datos = new int[capacidad];
    }

    // Inserta en el extremo lógico de llegada si queda espacio.
    public void encolar(int valor) {
        if (cantidad == datos.length) throw new IllegalStateException("Cola llena");
        datos[siguiente] = valor;
        // Reutiliza el comienzo del arreglo al alcanzar su extremo físico.
        siguiente = (siguiente + 1) % datos.length;
        cantidad++;
    }

    // Extrae el elemento más antiguo y libera su posición sin desplazar los demás.
    public int desencolar() {
        if (cantidad == 0) throw new IllegalStateException("Cola vacía");
        int valor = datos[inicio];
        inicio = (inicio + 1) % datos.length;
        cantidad--;
        return valor;
    }

    // Distingue la ocupación lógica de la capacidad reservada.
    public int cantidad() {
        return cantidad;
    }
}

// Salida esperada:
//   FIFO y wrap-around verificados
