// Tema:
// A* selecciona la celda con menor g+h; g es coste conocido y h la distancia Manhattan, admisible y consistente con pasos ortogonales unitarios. Se usa una cuadrícula pequeña, sin diagonales; coste óptimo conocido 6 por la cota Manhattan y un camino factible.
// Modalidad: ejecución real del algoritmo sobre datos pequeños de prueba.
// Compilar: javac --release 21 -encoding UTF-8 BusquedaAEstrella.java
// Ejecutar: java BusquedaAEstrella

public class BusquedaAEstrella {
    // Busca el costo de un camino desde la esquina superior izquierda hasta la inferior derecha del mapa de prueba.
    static int buscar(int[][] mapa) {
        int alto = mapa.length, ancho = mapa[0].length;
        // Registra el menor costo conocido hasta cada celda; infinito significa aún no alcanzada.
        int[][] g = new int[alto][ancho];
        boolean[][] cerrado = new boolean[alto][ancho];
        for (int[] fila : g) java.util.Arrays.fill(fila, Integer.MAX_VALUE);
        g[0][0] = 0;
        int[] dx = {1,-1,0,0}, dy = {0,0,1,-1};
        while (true) {
            // Selecciona de entre las celdas abiertas la que minimiza f=g+h.
            int bx = -1, by = -1, mejor = Integer.MAX_VALUE;
            for (int y = 0; y < alto; y++)
                for (int x = 0; x < ancho; x++) {
                    if (cerrado[y][x] || g[y][x] == Integer.MAX_VALUE) continue;
                    // La distancia Manhattan al destino estima los pasos restantes sin sobrestimar el costo.
                    int f = g[y][x] + (ancho - 1 - x) + (alto - 1 - y);
                    if (f < mejor) { mejor = f; bx = x; by = y; }
                }
            // Si no quedan candidatos alcanzables, no existe un camino.
            if (bx == -1) return -1;
            // Al seleccionar el destino, la consistencia de la heurística garantiza su costo óptimo en este modelo.
            if (bx == ancho - 1 && by == alto - 1) return g[by][bx];
            // Cierra la celda cuyo costo ya se ha resuelto.
            cerrado[by][bx] = true;
            for (int i = 0; i < 4; i++) {
                int x = bx + dx[i], y = by + dy[i];
                if (x < 0 || x >= ancho || y < 0 || y >= alto || mapa[y][x] != 0 || cerrado[y][x]) continue;
                // Relaja la arista unitaria: conserva el mejor costo conocido del vecino.
                g[y][x] = Math.min(g[y][x], g[by][bx] + 1);
            }
        }
    }

    // Contrasta el resultado con el costo óptimo conocido de la cuadrícula.
    public static void main(String[] args) {
        int[][] mapa = {{0,0,0,0},{0,1,1,0},{0,0,0,0},{0,0,0,0}};
        int coste = buscar(mapa);
        System.out.println("Coste: " + coste);
        System.out.println("Optimo conocido: " + (coste == 6));
    }
}

// Salida esperada:
// Coste: 6
// Optimo conocido: true
