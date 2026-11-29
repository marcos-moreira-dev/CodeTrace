// Tema:
// Una comunicación asíncrona desacopla envío y recepción. Un buzón FIFO local modela entrega ordenada de un canal; no garantiza orden global ni durabilidad en una red real.
// Modalidad: modelo teórico; nodos y transporte simulados en una JVM.
// Compilar: javac --release 21 -encoding UTF-8 Mensaje.java Buzon.java MainMensajeria.java
// Ejecutar: java MainMensajeria

import java.util.ArrayDeque;
import java.util.Optional;

public class Buzon {
    // Representa mensajes pendientes de entrega en un canal FIFO local.
    private final ArrayDeque<Mensaje> cola = new ArrayDeque<>();
    // Deposita el mensaje sin exigir que el receptor lo consuma de inmediato.
    public void enviar(Mensaje mensaje) { cola.addLast(mensaje); }
    // Extrae el mensaje más antiguo; un buzón vacío se representa sin bloquear.
    public Optional<Mensaje> recibir() { return Optional.ofNullable(cola.pollFirst()); }
    // Permite observar el trabajo acumulado entre productores y consumidores.
    public int pendientes() { return cola.size(); }
}

// Salida esperada:
// Pendientes: 2
// pedido
// confirmacion
// Vacio: true
