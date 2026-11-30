// Tema:
// Prioridad de lectores: el primer lector adquiere el recurso, el último lo libera. Un flujo continuo de lectores puede aplazar al escritor. La salida final no presupone orden de ejecución.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 RecursoCompartido.java Lector.java Escritor.java MainPrioridadLectores.java
// Ejecutar: java MainPrioridadLectores

public class Escritor implements Runnable {
    private final RecursoCompartido recurso;
    // Asocia la tarea de escritura con el recurso compartido.
    public Escritor(RecursoCompartido recurso) { this.recurso = recurso; }
    // Solicita una actualización exclusiva del valor.
    public void run() {
        recurso.escribir();
    }
}

// Salida esperada:
// Valor final: 2
