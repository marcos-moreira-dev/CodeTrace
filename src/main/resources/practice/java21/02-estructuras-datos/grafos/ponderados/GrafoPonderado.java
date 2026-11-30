// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GrafoPonderado.java MainGrafoPonderado.java
// Ejecutar: java -cp . codetrace.practica.estructuras.grafoponderado.MainGrafoPonderado

package codetrace.practica.estructuras.grafoponderado;

import java.util.*;

/**
 * Grafo dirigido ponderado representado por listas de aristas.
 * addArista no agrega inversa. Un costo NEGATIVO es válido para
 * representar ciertos modelos, pero invalida Dijkstra. Aquí solo
 * se construye el dominio; no se fuerza un algoritmo de caminos.
 * Memoria O(V+E), inserción amortizada O(1).
 */
public final class GrafoPonderado {
    // Representa un destino y el peso del arco saliente.
    public record Arista(int destino,double peso) {}
    private final List<List<Arista>> ady;
    // Reserva una lista de adyacencia por vértice.
    public GrafoPonderado(int n) {
        if(n<=0)throw new IllegalArgumentException("Vértices");
        ady=new ArrayList<>();
        for(int i=0;i<n;i++)ady.add(new ArrayList<>());
    }
    // Registra un arco dirigido con peso finito; el modelo no crea automáticamente su inverso.
    public void conectar(int desde,int hacia,double peso) {
        if(!Double.isFinite(peso))throw new IllegalArgumentException("Peso finito");
        ady.get(desde).add(new Arista(hacia,peso));
        ady.get(hacia); // Validación de índice destino.
    }
    // Devuelve una copia de las aristas salientes de un vértice.
    public List<Arista> vecinos(int v) { return List.copyOf(ady.get(v)); }
}

// Salida esperada:
//   Aristas de origen: [Arista[destino=1, peso=4.5], Arista[destino=2, peso=7.0]]
