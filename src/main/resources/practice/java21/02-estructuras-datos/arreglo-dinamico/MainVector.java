// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . VectorEnteros.java MainVector.java
// Ejecutar: java -cp . codetrace.practica.vector.MainVector

package codetrace.practica.vector;

/**
 * Cliente para distinguir longitud lógica y capacidad de un vector.
 *
 * <p>Se agregan seis valores a un almacenamiento que inicia con
 * capacidad dos. La estrategia geométrica amortiza las copias. El
 * cliente demuestra la API pública sin tocar el arreglo interno.
 *
 * <p>Roles: VectorEnteros administra memoria y valida índices;
 * MainVector prepara un caso, ejecuta operaciones y presenta resultados.
 */
public final class MainVector {
    // Fuerza dos ampliaciones de capacidad y verifica que los datos conservan sus posiciones.
    public static void main(String[] args) {
        VectorEnteros vector = new VectorEnteros();
        for (int i = 1; i <= 6; i++) vector.agregar(i * 10);
        System.out.println("Elementos: " + vector.tamaño());
        System.out.println("Capacidad: " + vector.capacidad());
        System.out.println("Tercero: " + vector.obtener(2));
    }
}

/*
 * Salida esperada de consola:
 *   Elementos: 6
 *   Capacidad: 8
 *   Tercero: 30
 * La capacidad crece geométricamente 2 -> 4 -> 8, sin cambiar el tamaño lógico.
 */

