// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GrafoGenerico.java Vertice.java MainGrafoGenerico.java
// Ejecutar: java -cp . codetrace.practica.grafosgenericos.MainGrafoGenerico

package codetrace.practica.grafosgenericos;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * Grafo dirigido y ponderado sobre vértices genéricos de identidad estable.
 *
 * <p>Inspirado en el toolkit Graph/Vertex/Edge del repositorio de
 * estructuras de datos: se almacena cada vértice y un mapa de
 * destinos hacia pesos de sus aristas.
 *
 * <p>Memoria O(V+E); consultar vecinos promedio O(1) por mapa.
 * Aquí se prohíben pesos no finitos, pero se permiten negativos
 * como propiedad de los datos. La elección del algoritmo es
 * responsabilidad de quien consulta el grafo.
 */
public final class GrafoGenerico<T> {
    private final Map<Vertice<T>, Map<Vertice<T>, Double>> adj =
            new LinkedHashMap<>();

    // Registra la identidad del vértice sin modificar su mapa de conexiones si ya existe.
    public void agregarVertice(Vertice<T> vertice) {
        adj.putIfAbsent(Objects.requireNonNull(vertice), new LinkedHashMap<>());
    }

    // Crea o actualiza el peso de un arco dirigido entre vértices distintos.
    public void conectar(Vertice<T> desde, Vertice<T> hasta, double peso) {
        if (desde.equals(hasta) || !Double.isFinite(peso))
            throw new IllegalArgumentException("Grafo simple y pesos finitos");
        agregarVertice(desde);
        agregarVertice(hasta);
        adj.get(desde).put(hasta, peso);
    }

    // Expone una instantánea de destinos y pesos sin permitir modificar la estructura interna.
    public Map<Vertice<T>, Double> vecinos(Vertice<T> vertice) {
        Map<Vertice<T>, Double> vecinos = adj.get(vertice);
        if (vecinos == null) throw new IllegalArgumentException("Vértice ausente");
        return Collections.unmodifiableMap(new LinkedHashMap<>(vecinos));
    }

    // Obtiene una copia del conjunto de identidades registradas.
    public Set<Vertice<T>> vertices() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(adj.keySet()));
    }

    // Suma las conexiones salientes para contar los arcos dirigidos.
    public int aristas() {
        return adj.values().stream().mapToInt(Map::size).sum();
    }
}

// Salida esperada:
//   Vértices: 3
//   Latencias desde GYE: {UIO [Servidor[region=Quito, ip=10.0.0.2]]=12.0, CUE [Servidor[region=Cuenca, ip=10.0.0.3]]=18.0}
