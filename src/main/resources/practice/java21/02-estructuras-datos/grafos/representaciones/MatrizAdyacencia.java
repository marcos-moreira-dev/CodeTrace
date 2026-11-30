// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ListaAdyacencia.java MatrizAdyacencia.java MainRepresentaciones.java
// Ejecutar: java -cp . codetrace.practica.grafosrepresentaciones.MainRepresentaciones

package codetrace.practica.grafosrepresentaciones;

/**
 * Matriz de adyacencia de un grafo simple sin pesos.
 *
 * <p>Acceso a existencia de arista O(1). Memoria O(V^2) independientemente
 * de cuántas aristas existan. Útil en grafos pequeños/densos y en
 * algoritmos que necesitan consultas rápidas de pares de vértices.
 */
public final class MatrizAdyacencia {
    private final boolean[][] aristas;
    private final boolean dirigido;

    // Reserva una matriz cuadrada que inicialmente representa ausencia de aristas.
    public MatrizAdyacencia(int vertices, boolean dirigido) {
        if (vertices <= 0) throw new IllegalArgumentException("Cantidad de vértices");
        this.aristas = new boolean[vertices][vertices];
        this.dirigido = dirigido;
    }

    // Marca una celda por arco y su simétrica si el grafo no es dirigido.
    public void conectar(int a, int b) {
        comprobar(a);
        comprobar(b);
        if (a == b) throw new IllegalArgumentException("Sin lazos");
        aristas[a][b] = true;
        if (!dirigido) aristas[b][a] = true;
    }

    // Consulta directamente la celda correspondiente al par de vértices.
    public boolean tieneArista(int a, int b) {
        comprobar(a);
        comprobar(b);
        return aristas[a][b];
    }

    // Obtiene el número de filas de la matriz, equivalente al número de vértices.
    public int vertices() { return aristas.length; }
    // Valida los índices de la matriz.
    private void comprobar(int a) {
        if (a < 0 || a >= aristas.length) throw new IndexOutOfBoundsException(a);
    }
}

// Salida esperada:
//   Matriz 0-2: true
//   Lista 0-2: true
//   Vecinos de 2: [0, 3]
