// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Mochila01.java
// Ejecutar: java codetrace.practica.mochila.Mochila01
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.mochila;

/**
 * Cliente de la mochila 0/1 con capacidad entera no negativa.
 *
 * <p>Cada artículo puede elegirse cero o una vez. El estado dp[c]
 * representa el beneficio máximo para capacidad c usando los artículos
 * procesados. Iterar capacidad en orden DESCENDENTE evita utilizar
 * varias veces un mismo artículo: es la diferencia esencial frente
 * a la variante de mochila ilimitada.
 *
 * <p>Complejidad: O(n*C) tiempo, O(C) memoria. Esta complejidad es
 * seudopolinómica: C representa la capacidad numérica, no sus bits.
 */
public final class Mochila01 {
    private Mochila01() {}

    // Calcula el beneficio máximo con capacidad limitada y una sola selección por artículo.
    public static int mejorValor(int[] pesos, int[] valores, int capacidad) {
        if (pesos == null || valores == null || pesos.length != valores.length
                || capacidad < 0) throw new IllegalArgumentException("Entradas");
        // Cada posición guarda el mejor beneficio alcanzable para esa capacidad.
        int[] dp = new int[capacidad + 1];
        for (int i = 0; i < pesos.length; i++) {
            if (pesos[i] <= 0 || valores[i] < 0)
                throw new IllegalArgumentException("Peso/beneficio");
            // Recorre capacidades de mayor a menor para no reutilizar el artículo de esta iteración.
            for (int c = capacidad; c >= pesos[i]; c--) {
                // Compara excluir el artículo con incluirlo utilizando la capacidad restante.
                dp[c] = Math.max(dp[c], dp[c - pesos[i]] + valores[i]);
            }
        }
        return dp[capacidad];
    }

    // Demuestra la combinación óptima de artículos para capacidad ocho.
    public static void main(String[] args) {
        int[] pesos = {2, 3, 4, 5};
        int[] valores = {3, 4, 5, 8};
        System.out.println("Óptimo: " + mejorValor(pesos, valores, 8));
    }
}

// Salida esperada:
//   Óptimo: 12
