// Tema:
// NEW precede a start; un hilo esperando un latch puede entrar en WAITING. Se coordina la observación sin asumir un orden temporal arbitrario.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 EstadosHilo.java
// Ejecutar: java EstadosHilo

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class EstadosHilo {
    // Espera la terminación con plazo y señala un fallo si el hilo continúa activo.
    static void esperar(Thread hilo) throws InterruptedException {
        hilo.join(3000);
        if (hilo.isAlive()) {
            hilo.interrupt();
            throw new IllegalStateException("Hilo no finalizado");
        }
    }

    // Observa transiciones NEW, WAITING y TERMINATED de un hilo coordinado mediante un latch.
    public static void main(String[] args) throws Exception {
        // Mantiene al trabajador a la espera de una señal de liberación.
        CountDownLatch salida = new CountDownLatch(1);
        Thread hilo = new Thread(() -> {
            try { salida.await(); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        hilo.setDaemon(true);
        System.out.println(hilo.getState());
        hilo.start();
        try {
            long limite = System.nanoTime() + TimeUnit.SECONDS.toNanos(3);
            // Consulta el estado dentro de un plazo; no presupone que start cambie inmediatamente el estado a WAITING.
            while (hilo.getState() != Thread.State.WAITING && System.nanoTime() < limite)
                Thread.sleep(1);
            if (hilo.getState() != Thread.State.WAITING) throw new IllegalStateException("Estado no observado");
            System.out.println(hilo.getState());
        } finally {
            // Libera al trabajador incluso si falla la observación de su estado.
            salida.countDown();
        }
        esperar(hilo);
        System.out.println(hilo.getState());
    }
}

// Salida esperada:
// NEW
// WAITING
// TERMINATED
