// Tema:
// Cada JVM posee sus propias variables estáticas. Cambiar la variable del hijo no altera el estado del padre.
// Modalidad: ejecución real mediante API estándar de Java.
// Compilar: javac --release 21 -encoding UTF-8 Hijo.java Padre.java
// Ejecutar: java Padre

public class Hijo {
    // Estado estático propio de esta JVM, no compartido con la JVM que la inició.
    static int cantidad = 10;
    // Modifica el estado local del hijo para demostrar el aislamiento entre procesos.
    public static void main(String[] args) throws Exception {
        cantidad += 5;
        System.out.println("Hijo: " + cantidad);
    }
}

// Salida esperada:
// Hijo: 15
// Padre: 10
