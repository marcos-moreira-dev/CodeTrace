// Tema:
// Prioridad de lectores: el primer lector adquiere el recurso, el último lo libera. Un flujo continuo de lectores puede aplazar al escritor. La salida final no presupone orden de ejecución.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 RecursoCompartido.java Lector.java Escritor.java MainPrioridadLectores.java
// Ejecutar: java MainPrioridadLectores

import java.util.concurrent.Semaphore;

public class RecursoCompartido {
    // El mutex protege el contador de lectores; recurso controla el acceso exclusivo de escritores o del grupo lector.
    private final Semaphore mutex = new Semaphore(1), recurso = new Semaphore(1);
    private int lectores, valor;

    // Permite lecturas simultáneas mientras ningún escritor posea el recurso.
    public int leer() {
        mutex.acquireUninterruptibly();
        try {
            // El primer lector reserva el recurso en nombre de todo el grupo.
            if (++lectores == 1) recurso.acquireUninterruptibly();
        } finally { mutex.release(); }
        try { return valor; }
        finally {
            mutex.acquireUninterruptibly();
            // El último lector libera la reserva; los demás no la liberan prematuramente.
            try { if (--lectores == 0) recurso.release(); }
            finally { mutex.release(); }
        }
    }

    // Adquiere acceso exclusivo y modifica el valor sin coexistir con lectores activos.
    public void escribir() {
        recurso.acquireUninterruptibly();
        try { valor++; }
        finally { recurso.release(); }
    }
}

// Salida esperada:
// Valor final: 2
