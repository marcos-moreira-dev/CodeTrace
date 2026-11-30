// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GrafoGenerico.java Vertice.java MainGrafoGenerico.java
// Ejecutar: java -cp . codetrace.practica.grafosgenericos.MainGrafoGenerico

package codetrace.practica.grafosgenericos;

import java.util.Objects;

/**
 * Vértice con identificador estable y dato genérico T.
 *
 * <p>La igualdad depende del id, no de la información transportada.
 * Dos objetos con el mismo id representan el mismo nodo lógico
 * aunque el payload difiera. Eso permite a la red conservar identidad
 * cuando varían las propiedades de los servidores.
 *
 * <p>No es un record porque deliberadamente sobrescribimos la igualdad
 * semántica por id; un record normalmente incluye todos sus componentes
 * en equals y hashCode. El id es inmutable para no romper mapas hash.
 */
public final class Vertice<T> {
    private final String id;
    private final T dato;

    // Establece una identidad no vacía y un dato asociado no nulo.
    public Vertice(String id, T dato) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID");
        this.id = id;
        this.dato = Objects.requireNonNull(dato);
    }

    // Expone la identidad estable utilizada por el grafo.
    public String id() { return id; }
    // Consulta la información del dominio transportada por el vértice.
    public T dato() { return dato; }

    // Compara identidades lógicas, independientemente del dato transportado.
    @Override public boolean equals(Object otro) {
        return otro instanceof Vertice<?> vertice && id.equals(vertice.id);
    }

    // Deriva el hash de la misma identidad que utiliza equals.
    @Override public int hashCode() { return id.hashCode(); }
    // Presenta la identidad y el dato asociado para inspección.
    @Override public String toString() { return id + " [" + dato + "]"; }
}

// Salida esperada:
//   Vértices: 3
//   Latencias desde GYE: {UIO [Servidor[region=Quito, ip=10.0.0.2]]=12.0, CUE [Servidor[region=Cuenca, ip=10.0.0.3]]=18.0}
