// Tema:
// OPT reemplaza la página cuyo próximo uso está más lejos en el futuro. Es una referencia
// teórica: un sistema real no conoce toda la secuencia futura.
// Modalidad: simulación conceptual; no administra memoria real.
// Compilar: javac --release 21 -encoding UTF-8 FIFO.java LRU.java OPT.java MainReemplazo.java
// Ejecutar: java MainReemplazo

class OPT {
    // Calcula la cantidad de fallos bajo la política óptima que conoce las referencias futuras.
    static int fallos(int[] referencias, int capacidad) {
        int[] marcos = new int[capacidad];
        java.util.Arrays.fill(marcos, -1);
        int fallos = 0;
        for (int t = 0; t < referencias.length; t++) {
            boolean presente = false;
            for (int marco : marcos) if (marco == referencias[t]) presente = true;
            if (presente) continue;
            fallos++;
            int elegido = 0, masLejano = -1;
            for (int j = 0; j < capacidad; j++) {
                // Prefiere un marco libre antes de desalojar cualquier página residente.
                if (marcos[j] == -1) {
                    elegido = j;
                    break;
                }
                // Localiza el siguiente acceso a la página candidata; no volver a usarla equivale a la posición más lejana.
                int futuro = t + 1;
                while (futuro < referencias.length && referencias[futuro] != marcos[j]) {
                    futuro++;
                }
                // Conserva como víctima la página cuyo siguiente uso puede posponerse más.
                if (futuro > masLejano) {
                    masLejano = futuro;
                    elegido = j;
                }
            }
            marcos[elegido] = referencias[t];
        }
        return fallos;
    }
}

// Salida esperada:
// FIFO: 10
// LRU: 9
// OPT: 7
