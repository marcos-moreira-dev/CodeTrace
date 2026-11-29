// Tema:
// Prioridad de escritores: el primer escritor cierra la entrada y el último la reabre; lectores activos pueden terminar. No garantiza equidad absoluta y puede aplazar lectores.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 RecursoCompartido.java Lector.java Escritor.java MainPrioridadEscritores.java
// Ejecutar: java MainPrioridadEscritores

public class Lector implements Runnable {
    private final RecursoCompartido recurso;
    // Asocia la tarea de lectura al recurso coordinado.
    public Lector(RecursoCompartido recurso) { this.recurso = recurso; }
    // Solicita acceso de lectura que puede esperar mientras exista un grupo de escritores pendiente.
    public void run() {
        recurso.leer();
    }
}

// Salida esperada:
// Valor final: 2
