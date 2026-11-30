// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GrafoGenerico.java Vertice.java MainGrafoGenerico.java
// Ejecutar: java -cp . codetrace.practica.grafosgenericos.MainGrafoGenerico

package codetrace.practica.grafosgenericos;

/**
 * Cliente: una CDN como grafo genérico con identificadores estables.
 *
 * <p>Un servidor tiene una región y una dirección IP; un vértice
 * dispone de un id técnico duradero independiente de esos atributos.
 * La latencia entre dos nodos es el peso de una arista dirigida.
 *
 * <p>El modelo se aproxima al de tu repositorio de estructuras de datos,
 * pero evita copiarlo sin revisión. La clase Vertice define la identidad;
 * GrafoGenerico administra adyacencias; este cliente prepara la red.
 * Conexión de servidores no significa árbol, pues puede haber ciclos
 * y múltiples rutas alternativas.
 *
 * <p>Al comparar un segundo objeto con el mismo id, se ve por qué
 * las estructuras hash necesitan equals/hashCode coherentes.
 */
public final class MainGrafoGenerico {
    // Contiene los datos del dominio asociados a la identidad independiente del vértice.
    record Servidor(String region, String ip) { }

    // Modela una red ponderada y comprueba que cambiar atributos no cambia la igualdad por identificador.
    public static void main(String[] args) {
        var gye = new Vertice<>("GYE", new Servidor("Guayaquil", "10.0.0.1"));
        var uio = new Vertice<>("UIO", new Servidor("Quito", "10.0.0.2"));
        var cue = new Vertice<>("CUE", new Servidor("Cuenca", "10.0.0.3"));

        GrafoGenerico<Servidor> red = new GrafoGenerico<>();
        red.conectar(gye, uio, 12);
        red.conectar(gye, cue, 18);
        red.conectar(uio, cue, 8);
        System.out.println("Vértices: " + red.vertices().size());
        System.out.println("Latencias desde GYE: " + red.vecinos(gye));

        var mismoId = new Vertice<>("GYE",
                new Servidor("Guayaquil", "10.9.9.9"));
        if (!red.vertices().contains(mismoId) || red.aristas() != 3)
            throw new AssertionError("Identidad de vértice incorrecta");
    }
}

/*
 * Salida esperada de consola:
 *   Vértices: 3
 *   Latencias desde GYE: {UIO [Servidor[region=Quito, ip=10.0.0.2]]=12.0, CUE [Servidor[region=Cuenca, ip=10.0.0.3]]=18.0}
 * El mapa mantiene orden de inserción y los records muestran sus componentes.
 */

