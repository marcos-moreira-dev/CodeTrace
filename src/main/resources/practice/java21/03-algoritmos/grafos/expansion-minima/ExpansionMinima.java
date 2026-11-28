// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . UnionFind.java ExpansionMinima.java MainExpansionMinima.java
// Ejecutar: java codetrace.practica.grafosmst.MainExpansionMinima
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.grafosmst;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Prim y Kruskal para grafos NO dirigidos con pesos.
 *
 * <p>Ambos construyen un árbol de expansión mínima si el grafo es
 * conexo, o un bosque mínimo si hay varias componentes. Un MST NO
 * es un camino mínimo: minimiza la suma de aristas que conectan
 * todos los vértices sin ciclos, no el trayecto de un origen a otro.
 *
 * <p>Kruskal ordena aristas globalmente y usa Union-Find para evitar
 * ciclos. Prim expande componentes locales con una cola heap.
 * Kruskal O(E log E) y Prim O(E log E) con cola perezosa.
 */
public final class ExpansionMinima {
    // Representa una conexión no dirigida con costo entero.
    public record Arista(int a, int b, int peso) { }
    // Resume las aristas seleccionadas, su costo total y las componentes del bosque.
    public record Resultado(List<Arista> aristas, long costo, int componentes) { }

    private ExpansionMinima() {}

    // Verifica los extremos y rechaza lazos antes de construir el bosque.
    private static void validar(int vertices, List<Arista> aristas) {
        if (vertices <= 0 || aristas == null)
            throw new IllegalArgumentException("Grafo inválido");
        for (Arista e : aristas) {
            if (e == null || e.a < 0 || e.b < 0 || e.a >= vertices || e.b >= vertices
                    || e.a == e.b) throw new IllegalArgumentException("Arista inválida");
        }
    }

    // Selecciona aristas de menor peso globalmente sin unir vértices ya conectados.
    public static Resultado kruskal(int vertices, List<Arista> aristas) {
        validar(vertices, aristas);
        List<Arista> orden = new ArrayList<>(aristas);
        orden.sort(Comparator.comparingInt(Arista::peso));
        UnionFind uf = new UnionFind(vertices);
        List<Arista> seleccionadas = new ArrayList<>();
        long costo = 0;
        for (Arista e : orden) {
            // Una unión exitosa garantiza que la arista no introduce un ciclo.
            if (uf.unir(e.a(), e.b())) {
                seleccionadas.add(e);
                costo += e.peso();
            }
        }
        return new Resultado(List.copyOf(seleccionadas), costo, uf.componentes());
    }

    // Expande cada componente por la arista más barata de su frontera.
    public static Resultado prim(int vertices, List<Arista> aristas) {
        validar(vertices, aristas);
        List<List<Arista>> vecinos = new ArrayList<>();
        for (int v = 0; v < vertices; v++) vecinos.add(new ArrayList<>());
        for (Arista e : aristas) {
            vecinos.get(e.a()).add(e);
            // Registra la dirección inversa para recorrer el grafo no dirigido.
            vecinos.get(e.b()).add(new Arista(e.b(), e.a(), e.peso()));
        }
        boolean[] visto = new boolean[vertices];
        PriorityQueue<Arista> pq = new PriorityQueue<>(
                Comparator.comparingInt(Arista::peso));
        List<Arista> seleccionadas = new ArrayList<>();
        long costo = 0;
        int componentes = 0;
        // Comienza un nuevo árbol cuando encuentra un vértice de otra componente.
        for (int origen = 0; origen < vertices; origen++) {
            if (visto[origen]) continue;
            componentes++;
            visto[origen] = true;
            pq.addAll(vecinos.get(origen));
            while (!pq.isEmpty()) {
                Arista e = pq.poll();
                // Descarta aristas obsoletas de la cola cuyo destino ya pertenece al árbol.
                if (visto[e.b()]) continue;
                visto[e.b()] = true;
                seleccionadas.add(e);
                costo += e.peso();
                for (Arista siguiente : vecinos.get(e.b())) {
                    if (!visto[siguiente.b()]) pq.add(siguiente);
                }
            }
        }
        return new Resultado(List.copyOf(seleccionadas), costo, componentes);
    }
}

// Salida esperada:
//   Prim:    [Arista[a=0, b=2, peso=1], Arista[a=2, b=1, peso=2], Arista[a=1, b=3, peso=4], Arista[a=3, b=4, peso=1]] = 8
//   Kruskal: [Arista[a=0, b=2, peso=1], Arista[a=3, b=4, peso=1], Arista[a=1, b=2, peso=2], Arista[a=1, b=3, peso=4]] = 8
//   Seis vértices, dos componentes: 2
