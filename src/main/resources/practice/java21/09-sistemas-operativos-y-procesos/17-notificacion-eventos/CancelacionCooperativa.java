// Tema:
// Interrumpir un hilo solicita cooperación. Una operación bloqueante puede lanzar InterruptedException; el hilo decide cómo terminar.
// Modalidad: ejecución real mediante API estándar de Java.
// Compilar: javac --release 21 -encoding UTF-8 CancelacionCooperativa.java
// Ejecutar: java CancelacionCooperativa

import java.util.concurrent.*;

public class CancelacionCooperativa {
    // Coordina la interrupción de un hilo y comprueba que coopera con la solicitud de cancelación.
    public static void main(String[] args) throws Exception {
        CountDownLatch iniciado = new CountDownLatch(1);
        Thread trabajador = new Thread(() -> {
            iniciado.countDown();
            try {
                Thread.sleep(10000);
            // La espera bloqueante responde a la interrupción mediante una excepción; el trabajador restaura el indicador antes de terminar.
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("Cancelacion recibida");
            }
        });
        trabajador.start();
        try {
            if (!iniciado.await(3, TimeUnit.SECONDS)) throw new IllegalStateException("No inicio");
            trabajador.interrupt();
            // Espera la salida del hilo, pues solicitar una interrupción no garantiza terminación inmediata.
            trabajador.join(3000);
            System.out.println("Vivo: " + trabajador.isAlive());
        } finally {
            trabajador.interrupt();
        }
    }
}

// Salida esperada:
// Cancelacion recibida
// Vivo: false
