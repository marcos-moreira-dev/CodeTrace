// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . OrdenTopologico.java MainTopologico.java
// Ejecutar: java -cp . codetrace.practica.grafostopologico.MainTopologico

package codetrace.practica.grafostopologico;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Ordenamiento topológico de un DAG con el algoritmo de Kahn.
 *
 * <p>Una arista A -> B significa "A debe ocurrir antes que B".
 * El algoritmo comienza con nodos de grado de entrada cero y
 * elimina sus dependencias. Si quedan nodos sin procesar existe
 * al menos un ciclo y no hay orden topológico posible.
 *
 * <p>Complejidad O(V+E) tiempo y O(V+E) memoria del grafo.
 * Puede haber más de un orden válido para el mismo DAG.
 */
public final class OrdenTopologico {
    private final Map<String, Set<String>> salidas = new LinkedHashMap<>();

    // Registra una tarea aunque no tenga dependencias salientes.
    public void tarea(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Tarea");
        salidas.computeIfAbsent(nombre, ignorado -> new LinkedHashSet<>());
    }

    // Agrega una restricción de precedencia; el conjunto evita duplicar una arista.
    public void antesQue(String previa, String siguiente) {
        tarea(previa);
        tarea(siguiente);
        salidas.get(previa).add(siguiente);
    }

    // Aplica Kahn para construir un orden compatible con todas las precedencias.
    public List<String> ordenar() {
        Map<String, Integer> grados = new LinkedHashMap<>();
        for (String v : salidas.keySet()) grados.put(v, 0);
        for (Set<String> vecinos : salidas.values())
            for (String destino : vecinos) grados.merge(destino, 1, Integer::sum);

        // Mantiene las tareas que ya no tienen predecesores pendientes.
        ArrayDeque<String> cola = new ArrayDeque<>();
        for (var entrada : grados.entrySet())
            if (entrada.getValue() == 0) cola.addLast(entrada.getKey());

        List<String> orden = new ArrayList<>();
        while (!cola.isEmpty()) {
            String actual = cola.removeFirst();
            orden.add(actual);
            for (String destino : salidas.get(actual)) {
                // Elimina una dependencia satisfecha; si el grado llega a cero, la tarea puede ejecutarse.
                int nuevo = grados.merge(destino, -1, Integer::sum);
                if (nuevo == 0) cola.addLast(destino);
            }
        }
        // Si quedan tareas pendientes sin candidatos de grado cero, existe un ciclo.
        if (orden.size() != salidas.size())
            throw new IllegalStateException("Dependencias cíclicas: no existe orden");
        return List.copyOf(orden);
    }
}

// Salida esperada:
//   Orden permitido: [Fuentes, Compilar, Pruebas, Empaquetar, Desplegar]
//   Ciclo detectado correctamente
