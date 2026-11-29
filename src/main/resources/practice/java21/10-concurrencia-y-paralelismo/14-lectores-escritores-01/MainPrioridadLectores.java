// Tema:
// Prioridad de lectores: el primer lector adquiere el recurso, el último lo libera. Un flujo continuo de lectores puede aplazar al escritor. La salida final no presupone orden de ejecución.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 RecursoCompartido.java Lector.java Escritor.java MainPrioridadLectores.java
// Ejecutar: java MainPrioridadLectores

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class MainPrioridadLectores {
    // Inicia los participantes concurrentemente y comprueba que todos finalicen.
    static void ejecutar(Runnable... tareas) throws Exception {
        try (ExecutorService pool = Executors.newFixedThreadPool(tareas.length)) {
            java.util.ArrayList<Future<?>> resultados = new java.util.ArrayList<>();
            try {
                for (Runnable tarea : tareas) resultados.add(pool.submit(tarea));
                for (Future<?> resultado : resultados) resultado.get(5, TimeUnit.SECONDS);
            } finally { pool.shutdownNow(); }
        }
    }

    // Mezcla lectores y escritores y verifica el valor final, sin exigir un orden particular de lectura.
    public static void main(String[] args) throws Exception {
        RecursoCompartido recurso = new RecursoCompartido();
        ejecutar(new Lector(recurso), new Escritor(recurso), new Lector(recurso), new Escritor(recurso));
        System.out.println("Valor final: " + recurso.leer());
    }
}

// Salida esperada:
// Valor final: 2
