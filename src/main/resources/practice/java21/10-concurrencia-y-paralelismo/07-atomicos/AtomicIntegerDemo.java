// Tema:
// AtomicInteger permite incrementar un contador compartido sin separar lectura y escritura.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 AtomicIntegerDemo.java
// Ejecutar: java AtomicIntegerDemo

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class AtomicIntegerDemo {
    // Crea e inicia un trabajador independiente para la demostración.
    static Thread iniciar(Runnable tarea) {
        Thread hilo = new Thread(tarea);
        hilo.setDaemon(true);
        hilo.start();
        return hilo;
    }
    // Espera la terminación del trabajador con un límite y detecta si sigue activo.
    static void esperar(Thread hilo) throws InterruptedException {
        hilo.join(3000);
        if (hilo.isAlive()) {
            hilo.interrupt();
            throw new IllegalStateException("Hilo no finalizado");
        }
    }

    // Comprueba que dos trabajadores pueden incrementar el mismo contador sin perder actualizaciones.
    public static void main(String[] args) throws Exception {
        AtomicInteger contador = new AtomicInteger();
        Runnable tarea = () -> {
            // Cada incrementAndGet realiza una actualización indivisible del valor compartido.
            for (int i = 0; i < 1000; i++) contador.incrementAndGet();
        };
        Thread a = iniciar(tarea);
        Thread b = iniciar(tarea);
        esperar(a);
        esperar(b);
        System.out.println(contador.get());
    }
}

// Salida esperada:
// 2000
