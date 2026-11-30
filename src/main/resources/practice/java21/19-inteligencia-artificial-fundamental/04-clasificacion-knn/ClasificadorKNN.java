// Tema:
// KNN clasifica por mayoría de k vecinos más cercanos. Aquí las características tienen igual escala, se usa Manhattan y se resuelven empates de distancia por orden de muestra y de voto por etiqueta menor.
// Modalidad: ejecución real del algoritmo sobre datos pequeños de prueba.
// Compilar: javac --release 21 -encoding UTF-8 ClasificadorKNN.java
// Ejecutar: java ClasificadorKNN

public class ClasificadorKNN {
    // Predice una de dos clases mediante los votos de las k muestras etiquetadas más cercanas.
    static int clasificar(int[][] muestras, int[] clases, int[] punto, int k) {
        if (k < 1 || k > muestras.length || clases.length != muestras.length)
            throw new IllegalArgumentException("Datos");
        // Marca vecinos ya elegidos para que cada muestra aporte como máximo un voto.
        boolean[] usados = new boolean[muestras.length];
        int[] votos = new int[2];
        for (int vecino = 0; vecino < k; vecino++) {
            int mejor = -1;
            long menor = Long.MAX_VALUE;
            // Busca el vecino pendiente con menor distancia Manhattan.
            for (int i = 0; i < muestras.length; i++) {
                if (usados[i]) continue;
                long d = 0;
                for (int j = 0; j < punto.length; j++)
                    d += Math.abs((long) punto[j] - muestras[i][j]);
                // La comparación estricta conserva el primer vecino si las distancias empatan.
                if (d < menor) { menor = d; mejor = i; }
            }
            usados[mejor] = true;
            votos[clases[mejor]]++;
        }
        // La mayoría determina la clase; el empate se resuelve con la etiqueta 0.
        return votos[1] > votos[0] ? 1 : 0;
    }

    // Contrasta dos consultas cercanas a regiones distintas de las muestras etiquetadas.
    public static void main(String[] args) {
        int[][] muestras = {{1,1},{2,1},{1,2},{8,8},{9,8},{8,9}};
        int[] clases = {0,0,0,1,1,1};
        System.out.println("Cerca de origen: " + clasificar(muestras, clases, new int[]{2,2}, 3));
        System.out.println("Lejos de origen: " + clasificar(muestras, clases, new int[]{9,9}, 3));
    }
}

// Salida esperada:
// Cerca de origen: 0
// Lejos de origen: 1
