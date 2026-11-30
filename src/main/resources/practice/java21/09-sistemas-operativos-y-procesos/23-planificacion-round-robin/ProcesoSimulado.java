// Tema:
// Round Robin asigna un quantum máximo por turno y devuelve procesos incompletos a la cola. Modelo acotado con todos los trabajos listos en t=0; no representa el planificador real.
// Modalidad: modelo teórico; no reproduce el kernel real.
// Compilar: javac --release 21 -encoding UTF-8 ProcesoSimulado.java RoundRobin.java MainRoundRobin.java
// Ejecutar: java MainRoundRobin

// Representa la ráfaga de CPU de cada participante; esta simulación solo admite llegada cero.
public record ProcesoSimulado(String id, int llegada, int duracion) { }

// Salida esperada:
// AABBCAABA
