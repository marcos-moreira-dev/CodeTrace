// Tema:
// Prioridad de escritores: el primer escritor cierra la entrada y el último la reabre; lectores activos pueden terminar. No garantiza equidad absoluta y puede aplazar lectores.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 RecursoCompartido.java Lector.java Escritor.java MainPrioridadEscritores.java
// Ejecutar: java MainPrioridadEscritores

public class Escritor implements Runnable {
    private final RecursoCompartido recurso;
    // Asocia el escritor al recurso que regula la prioridad de acceso.
    public Escritor(RecursoCompartido recurso) { this.recurso = recurso; }
    // Solicita escritura exclusiva a través de la política que favorece a escritores pendientes.
    public void run() {
        recurso.escribir();
    }
}

// Salida esperada:
// Valor final: 2
