// Tema:
// Prethreading: dos trabajadores se crean antes de aceptar conexiones. Una cola acotada guarda trabajos pendientes; el ejemplo limita admisión a tres clientes y no es un servidor de producción.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 Servidor.java Cliente.java MainServidorPool.java
// Ejecutar: java MainServidorPool

import java.net.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.ArrayList;
import java.util.List;

public class Servidor implements AutoCloseable {
    private static final int MAX_CLIENTES = 3;
    private final ServerSocket escucha = new ServerSocket(0, MAX_CLIENTES, InetAddress.getLoopbackAddress());
    // Limita el número de trabajadores activos y el tamaño de la cola de conexiones pendientes.
    private final ThreadPoolExecutor trabajadores = new ThreadPoolExecutor(2, 2, 0,
            TimeUnit.SECONDS, new ArrayBlockingQueue<>(MAX_CLIENTES),
            new ThreadPoolExecutor.AbortPolicy());
    // Configura el plazo de aceptación e inicia los trabajadores antes de recibir clientes.
    public Servidor() throws IOException {
        escucha.setSoTimeout(4000);
        trabajadores.prestartAllCoreThreads();
    }
    // Devuelve el puerto local disponible para los clientes.
    public int puerto() { return escucha.getLocalPort(); }

    // Procesa una petición delimitada y cierra su conexión sin conservar recursos del cliente.
    private static void responder(Socket socket) throws IOException {
        try (socket) {
            socket.setSoTimeout(3000);
            String mensaje = new DataInputStream(socket.getInputStream()).readUTF();
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            salida.writeUTF("OK " + mensaje);
            salida.flush();
        }
    }

    // Delega conexiones aceptadas al pool y espera los resultados de las tareas admitidas.
    public void atender() throws Exception {
        List<Future<?>> tareas = new ArrayList<>();
        
        try {
            // El número máximo de conexiones aceptadas acota los recursos de este ejemplo.
            for (int i = 0; i < MAX_CLIENTES; i++) {
                Socket socket = escucha.accept();
                try {
                    // La tarea puede esperar en la cola si los dos trabajadores están ocupados.
                    tareas.add(trabajadores.submit(() -> { responder(socket); return null; }));
                } catch (RuntimeException | Error e) {
                    socket.close();
                    throw e;
                }
            }
            for (Future<?> tarea : tareas) tarea.get(5, TimeUnit.SECONDS);
        } finally {
            trabajadores.shutdownNow();
            if (!trabajadores.awaitTermination(4, TimeUnit.SECONDS))
                throw new IllegalStateException("Trabajadores no terminados");
        }
    }
    // Solicita el cierre del ejecutor y libera el socket de escucha.
    public void close() throws IOException {
        trabajadores.shutdownNow();
        escucha.close();
    }
}

// Salida esperada:
// OK pan
// OK leche
// OK arroz
