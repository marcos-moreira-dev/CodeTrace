// Tema:
// Barbero dormilón: una cola representa las sillas de espera. offer rechaza si no hay sitio; take espera si no hay clientes. Se llena la sala antes de iniciar el servicio para que el rechazo sea reproducible; un centinela cierra la barbería.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 Barberia.java Barbero.java Cliente.java MainBarberia.java
// Ejecutar: java MainBarberia

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Barberia {
    // Representa las dos sillas de espera; no incluye al cliente que ya está siendo atendido.
    private final ArrayBlockingQueue<Integer> sillas = new ArrayBlockingQueue<>(2);
    private final AtomicInteger atendidos = new AtomicInteger();
    // Admite al cliente sin bloquear si queda una silla disponible.
    public boolean entrar(int cliente) { return sillas.offer(cliente); }
    // Espera un cliente cuando la sala está vacía, representando al barbero dormido.
    public int siguiente() throws InterruptedException { return sillas.take(); }
    // Publica el centinela después de los clientes pendientes para cerrar el servicio ordenadamente.
    public void terminarServicio() throws InterruptedException { sillas.put(-1); }
    // Contabiliza una atención completada mediante una operación atómica.
    public void cortar() { atendidos.incrementAndGet(); }
    // Consulta la cantidad de servicios realizados.
    public int atendidos() { return atendidos.get(); }
}

// Salida esperada:
// Cliente 1: true
// Cliente 2: true
// Cliente 3: false
// Atendidos: 2
