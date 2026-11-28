// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . UnionFind.java ExpansionMinima.java MainExpansionMinima.java
// Ejecutar: java codetrace.practica.grafosmst.MainExpansionMinima
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.grafosmst;

/**
 * Disjoint Set Union (DSU) / Union-Find de componentes disjuntas.
 *
 * <p>La compresión de caminos reduce la profundidad durante find.
 * Union by rank conecta la raíz más baja bajo la más alta.
 * El costo amortizado es casi constante, O(alfa(V)).
 *
 * <p>No es un grafo completo ni un recorrido: es la estructura
 * auxiliar que Kruskal necesita para detectar si una arista
 * conectaría vértices ya pertenecientes al mismo componente.
 */
public final class UnionFind {
    private final int[] padre, rango;
    private int componentes;

    // Inicializa cada vértice como una componente disjunta independiente.
    public UnionFind(int vertices) {
        if (vertices <= 0) throw new IllegalArgumentException("Cantidad de vértices");
        padre = new int[vertices];
        rango = new int[vertices];
        componentes = vertices;
        for (int i = 0; i < vertices; i++) padre[i] = i;
    }

    // Busca el representante del conjunto y comprime el camino para acelerar búsquedas futuras.
    public int encontrar(int id) {
        if (id < 0 || id >= padre.length) throw new IndexOutOfBoundsException(id);
        if (padre[id] != id) padre[id] = encontrar(padre[id]);
        return padre[id];
    }

    // Une componentes distintas; si ya comparten raíz, añadir la arista formaría un ciclo.
    public boolean unir(int a, int b) {
        int raizA = encontrar(a), raizB = encontrar(b);
        if (raizA == raizB) return false;
        // Une por rango para limitar la altura del bosque de representantes.
        if (rango[raizA] < rango[raizB]) {
            padre[raizA] = raizB;
        } else if (rango[raizA] > rango[raizB]) {
            padre[raizB] = raizA;
        } else {
            padre[raizB] = raizA;
            rango[raizA]++;
        }
        componentes--;
        return true;
    }

    // Indica cuántos conjuntos disjuntos quedan después de las uniones.
    public int componentes() { return componentes; }
}

// Salida esperada:
//   Prim:    [Arista[a=0, b=2, peso=1], Arista[a=2, b=1, peso=2], Arista[a=1, b=3, peso=4], Arista[a=3, b=4, peso=1]] = 8
//   Kruskal: [Arista[a=0, b=2, peso=1], Arista[a=3, b=4, peso=1], Arista[a=1, b=2, peso=2], Arista[a=1, b=3, peso=4]] = 8
//   Seis vértices, dos componentes: 2
