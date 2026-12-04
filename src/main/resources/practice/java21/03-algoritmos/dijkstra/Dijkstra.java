// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d "$env:TEMP\ct-java21" (Get-ChildItem -Recurse -Filter *.java).FullName
// Ejecutar: java -cp "$env:TEMP\ct-java21" Dijkstra
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public final class Dijkstra {
    public record Arista(int destino, int costo) { }

    public static int[] menoresDistancias(List<List<Arista>> grafo, int inicio) {
        // Dijkstra exige pesos no negativos en todo el grafo.
        for (List<Arista> vecinos : grafo) {
            for (Arista arista : vecinos) {
                if (arista.costo() < 0) {
                    throw new IllegalArgumentException("Peso negativo");
                }
                if (arista.destino() < 0 || arista.destino() >= grafo.size()) {
                    throw new IllegalArgumentException("Destino inválido");
                }
            }
        }
        // Integer.MAX_VALUE representa infinito; las rutas de costo igual
        // o superior a ese límite no se representan en este ejemplo.
        int[] distancia = new int[grafo.size()];
        Arrays.fill(distancia, Integer.MAX_VALUE);
        distancia[inicio] = 0;
        PriorityQueue<int[]> cola = new PriorityQueue<>(
                Comparator.comparingInt(par -> par[0]));
        cola.add(new int[]{0, inicio});
        while (!cola.isEmpty()) {
            int[] actual = cola.remove();
            int costo = actual[0];
            int nodo = actual[1];
            if (costo != distancia[nodo]) continue; // Entrada obsoleta.
            for (Arista arista : grafo.get(nodo)) {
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

    public static void main(String[] args) {
        var grafo = List.of(
                List.of(new Arista(1, 2), new Arista(2, 8)),
                List.of(new Arista(2, 3)),
                List.<Arista>of());
        System.out.println(Arrays.toString(menoresDistancias(grafo, 0)));

        // Un arco negativo en otro componente también viola el contrato.
        var negativo = List.of(List.<Arista>of(), List.of(new Arista(0, -1)));
        try {
            menoresDistancias(negativo, 0);
            throw new AssertionError("Aceptó peso negativo");
        } catch (IllegalArgumentException esperado) {
            // Correcto: el grafo completo fue validado.
        }
    }
}

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   $out=Join-Path $env:TEMP "ct-practica-java"
 *   New-Item -ItemType Directory -Force -Path $out | Out-Null
 *   javac --release 21 -encoding UTF-8 -d $out (Get-ChildItem -Recurse -Filter *.java).FullName
 *   java -cp $out Dijkstra
 * Salida esperada:
 *   [0, 2, 5]
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
