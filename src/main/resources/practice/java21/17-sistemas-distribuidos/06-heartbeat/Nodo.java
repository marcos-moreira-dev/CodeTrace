// Tema:
// Un detector por heartbeat sospecha de un nodo si transcurre demasiado tiempo sin recibir noticias. Una demora de red puede producir una sospecha falsa. Tiempo discreto y controlado, no monitor de red real.
// Modalidad: modelo teórico; nodos y transporte simulados en una JVM.
// Compilar: javac --release 21 -encoding UTF-8 Nodo.java DetectorFallos.java MainHeartbeat.java
// Ejecutar: java MainHeartbeat

public class Nodo {
    private final String id;
    // Identifica al participante que emitirá avisos de actividad.
    public Nodo(String id) { this.id = id; }
    // Expone la identidad estable usada para correlacionar latidos.
    public String id() { return id; }
    // Simula la entrega de una señal de actividad al detector.
    public void latido(DetectorFallos detector, int instante) { detector.recibir(id, instante); }
}

// Salida esperada:
// t=4: false
// t=5: true
// t=6: false
