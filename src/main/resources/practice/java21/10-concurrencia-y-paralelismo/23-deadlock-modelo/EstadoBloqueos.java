// Tema:
// Grafo de espera con recursos exclusivos de una instancia. Una arista i→j significa que i espera un recurso retenido por j. Un ciclo representa interbloqueo bajo estos supuestos; no se bloquea la JVM.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 EstadoBloqueos.java MainDeadlock.java
// Ejecutar: java MainDeadlock

public class EstadoBloqueos {
    private final int[] esperaA;
    // Copia el grafo de espera para analizar una instantánea estable de las dependencias.
    public EstadoBloqueos(int[] esperaA) { this.esperaA = esperaA.clone(); }
    // Busca una cadena cerrada de espera entre participantes con recursos exclusivos.
    public boolean ciclo() {
        for (int origen = 0; origen < esperaA.length; origen++) {
            // Registra solo los nodos de la trayectoria actual: volver a uno de ellos demuestra una espera circular.
            boolean[] visitado = new boolean[esperaA.length];
            int actual = origen;
            while (actual != -1) {
                if (visitado[actual]) return true;
                visitado[actual] = true;
                // Sigue al propietario del recurso solicitado; -1 indica que la cadena no tiene otra dependencia.
                actual = esperaA[actual];
            }
        }
        return false;
    }
}

// Salida esperada:
// Ciclo: true
// Ciclo: false
