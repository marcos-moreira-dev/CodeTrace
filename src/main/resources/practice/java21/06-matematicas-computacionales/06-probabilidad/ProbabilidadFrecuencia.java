// Tema:
// La frecuencia relativa aproxima una probabilidad al repetir experimentos.
// Una semilla fija permite reproducir esta simulación de un dado justo.
// Modalidad: modelo matemático.
// Compilar: javac --release 21 -encoding UTF-8 ProbabilidadFrecuencia.java
// Ejecutar: java ProbabilidadFrecuencia

import java.util.Random;

public class ProbabilidadFrecuencia {
    // Estima la probabilidad de obtener una cara determinada en lanzamientos de un dado justo.
    public static void main(String[] args) {
        Random azar = new Random(42);
        int exitos = 0, pruebas = 6000;
        for (int i = 0; i < pruebas; i++) {
            if (azar.nextInt(6) == 0) exitos++;
        }
        // La frecuencia empírica aproxima 1/6; no es necesariamente igual en una muestra finita.
        double frecuencia = (double) exitos / pruebas;
        System.out.printf(java.util.Locale.ROOT, "Frecuencia: %.4f%n", frecuencia);
    }
}

// Salida esperada:
// Frecuencia: 0.1623
