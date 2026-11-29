// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GrafoPesado.java CaminosMinimos.java MainCaminosMinimos.java MainCasosLimite.java
// Ejecutar: java -cp . codetrace.practica.grafoscaminos.MainCaminosMinimos

package codetrace.practica.grafoscaminos;

import java.util.ArrayList;
import java.util.List;

/**
 * Grafo dirigido y ponderado, con aristas finitas y listas de adyacencia.
 *
 * <p>Se permiten pesos negativos porque Bellman-Ford y Floyd–Warshall
 * pueden manejarlos bajo ciertas condiciones. Dijkstra exige una
 * precondición más estricta (todos los pesos no negativos).
 */
public final class GrafoPesado {
    // Arco dirigido cuyo peso expresa el costo de recorrerlo.
    public record Arista(int origen, int destino, double peso) { }

    private final List<List<Arista>> adyacencia;
    private final List<Arista> aristas = new ArrayList<>();

    // Inicializa una lista de vecinos por vértice.
    public GrafoPesado(int vertices) {
        if (vertices <= 0) throw new IllegalArgumentException("Número de vértices");
        adyacencia = new ArrayList<>();
        for (int i = 0; i < vertices; i++) adyacencia.add(new ArrayList<>());
    }

    // Agrega una arista a la adyacencia de su origen y al inventario global usado por otros algoritmos.
    public void conectar(int desde, int hasta, double peso) {
        comprobar(desde);
        comprobar(hasta);
        if (!Double.isFinite(peso)) throw new IllegalArgumentException("Peso no finito");
        Arista arista = new Arista(desde, hasta, peso);
        adyacencia.get(desde).add(arista);
        aristas.add(arista);
    }

    // Devuelve el tamaño del conjunto de vértices.
    public int vertices() { return adyacencia.size(); }
    // Expone una copia de las aristas salientes para recorridos locales.
    public List<Arista> vecinos(int id) {
        comprobar(id);
        return List.copyOf(adyacencia.get(id));
    }
    // Expone todas las aristas para algoritmos que requieren pasadas globales.
    public List<Arista> aristas() { return List.copyOf(aristas); }

    // Valida que un identificador corresponda a un vértice existente.
    public void comprobar(int id) {
        if (id < 0 || id >= vertices()) throw new IndexOutOfBoundsException(id);
    }
}

// Salida esperada:
//   Ruta A-E: [0, 2, 1, 3, 4]
//   Dijkstra: 7.0
//   Bellman-Ford: 7.0
//   Floyd-Warshall: 7.0
//   Bellman-Ford con arista negativa: 2.0
//   Dijkstra rechaza pesos negativos correctamente
