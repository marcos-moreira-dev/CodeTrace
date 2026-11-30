// Tema:
// Stop-and-wait: se envía una trama, se espera ACK y se retransmite si se pierde. El receptor distingue duplicados por número de secuencia. Modelo determinista: se pierde el primer ACK, no se implementa temporizador de red real.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 CanalSimulado.java StopAndWait.java MainStopAndWait.java
// Ejecutar: java MainStopAndWait

public class CanalSimulado {
    private int esperado, entregas, intentos;
    // Simula la entrega de una trama y la pérdida de su primer ACK.
    public boolean transmitir(int secuencia) {
        intentos++;
        // Entrega al consumidor solo la secuencia esperada y alterna el número para detectar duplicados.
        if (secuencia == esperado) {
            entregas++;
            esperado = 1 - esperado;
        }
        return intentos != 1; // Primer ACK perdido.
    }
    // Cuenta las entregas al consumidor, no todos los intentos de transmisión.
    public int entregas() { return entregas; }
}

// Salida esperada:
// Intentos: 2
// Entregas: 1
