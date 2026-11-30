// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Dijkstra.java
// Ejecutar: java -cp . Dijkstra
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public final class Dijkstra {
    // Representa un arco saliente con vértice destino y costo.
    public record Arista(int destino, int costo) { }

    // Calcula distancias mínimas desde un origen para pesos no negativos y costos representables por int.
    public static int[] menoresDistancias(List<List<Arista>> grafo, int inicio) {
        int[] distancia = new int[grafo.size()];
        // Usa el máximo entero como infinito para destinos aún no alcanzados.
        Arrays.fill(distancia, Integer.MAX_VALUE);
        distancia[inicio] = 0;
        // Prioriza el candidato de menor distancia acumulada.
        PriorityQueue<int[]> cola = new PriorityQueue<>(
                Comparator.comparingInt(par -> par[0]));
        cola.add(new int[]{0, inicio});
        while (!cola.isEmpty()) {
            int[] actual = cola.remove();
            int costo = actual[0], nodo = actual[1];
            // Descarta una entrada que quedó desactualizada tras descubrir un camino mejor.
            if (costo != distancia[nodo]) continue; // Entrada obsoleta.
            for (Arista arista : grafo.get(nodo)) {
                if (arista.costo() < 0)
                    throw new IllegalArgumentException("Peso negativo");
                // Relaja la arista solo si la suma no desborda y mejora estrictamente la distancia conocida.
                if (costo <= Integer.MAX_VALUE - arista.costo()
                        && costo + arista.costo() < distancia[arista.destino()]) {
                    int nuevo = costo + arista.costo();
                    distancia[arista.destino()] = nuevo;
                    cola.add(new int[]{nuevo, arista.destino()});
                }
            }
        }
        return distancia;
    }

    // Ilustra un camino indirecto que resulta más barato que la arista directa.
    public static void main(String[] args) {
        var grafo = List.of(
                List.of(new Arista(1, 2), new Arista(2, 8)),
                List.of(new Arista(2, 3)),
                List.<Arista>of());
        System.out.println(Arrays.toString(menoresDistancias(grafo, 0)));
    }
}

// Salida esperada:
//   [0, 2, 5]
