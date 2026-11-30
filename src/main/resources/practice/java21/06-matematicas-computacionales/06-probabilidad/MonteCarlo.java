// Tema:
// En un cuadrado unitario, la fracción de puntos dentro de un cuarto de círculo
// aproxima pi/4. La tolerancia expresa error de muestreo, no igualdad exacta.
// Modalidad: modelo matemático.
// Compilar: javac --release 21 -encoding UTF-8 MonteCarlo.java
// Ejecutar: java MonteCarlo

import java.util.Random;

public class MonteCarlo {
    // Estima pi mediante la proporción de puntos uniformes que caen dentro de un cuarto de círculo.
    public static void main(String[] args) {
        // Fija la semilla para que la estimación sea reproducible.
        Random azar = new Random(42);
        int dentro = 0, pruebas = 20000;
        for (int i = 0; i < pruebas; i++) {
            double x = azar.nextDouble(), y = azar.nextDouble();
            // La desigualdad identifica puntos a distancia del origen menor o igual al radio unitario.
            if (x * x + y * y <= 1) dentro++;
        }
        // La razón de áreas del cuarto de círculo al cuadrado es pi/4. Multiplicar por cuatro estima pi.
        double estimacion = 4.0 * dentro / pruebas;
        System.out.printf(java.util.Locale.ROOT, "Pi aproximado: %.4f%n", estimacion);
    }
}

// Salida esperada:
// Pi aproximado: 3.1254
