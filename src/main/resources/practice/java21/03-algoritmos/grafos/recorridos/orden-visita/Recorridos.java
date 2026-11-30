// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Recorridos.java MainRecorridos.java
// Ejecutar: java -cp . codetrace.practica.recorridos.MainRecorridos

package codetrace.practica.recorridos;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * BFS y DFS sobre listas de adyacencia de un grafo dirigido.
 *
 * <p>BFS utiliza cola FIFO y descubre nodos por distancia en aristas
 * desde el origen, útil para caminos mínimos en grafos sin pesos.
 * DFS usa pila LIFO y profundiza antes de retroceder. Ambas recorren
 * O(V+E) tiempo si la representación permite acceder a vecinos.
 */
public final class Recorridos {
    private Recorridos() {}

    // Recorre los vértices alcanzables por niveles usando una cola FIFO.
    public static List<String> bfs(Map<String, List<String>> grafo, String inicio) {
        if (!grafo.containsKey(inicio)) throw new IllegalArgumentException("Origen ausente");
        List<String> orden = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        ArrayDeque<String> cola = new ArrayDeque<>();
        cola.add(inicio);
        visitados.add(inicio);
        while (!cola.isEmpty()) {
            String actual = cola.removeFirst();
            orden.add(actual);
            for (String vecino : grafo.getOrDefault(actual, List.of())) {
                // Marca al encolar para impedir que se agregue dos veces el mismo vértice.
                if (visitados.add(vecino)) cola.addLast(vecino);
            }
        }
        return orden;
    }

    // Explora en profundidad mediante una pila explícita, sin recursión.
    public static List<String> dfs(Map<String, List<String>> grafo, String inicio) {
        if (!grafo.containsKey(inicio)) throw new IllegalArgumentException("Origen ausente");
        List<String> orden = new ArrayList<>();
        Set<String> visitados = new HashSet<>();
        ArrayDeque<String> pila = new ArrayDeque<>();
        pila.push(inicio);
        while (!pila.isEmpty()) {
            String actual = pila.pop();
            // Descarta entradas repetidas al extraerlas de la pila.
            if (!visitados.add(actual)) continue;
            orden.add(actual);
            List<String> vecinos = grafo.getOrDefault(actual, List.of());
            // Apila los vecinos al revés para visitar primero el que figura al inicio de la lista.
            for (int i = vecinos.size() - 1; i >= 0; i--) {
                if (!visitados.contains(vecinos.get(i))) pila.push(vecinos.get(i));
            }
        }
        return orden;
    }
}

// Salida esperada:
//   BFS: [A, B, C, D, E]
//   DFS: [A, B, D, C, E]
