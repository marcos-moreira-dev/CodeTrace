// Tema:
// Panadería de Lamport: los participantes eligen tickets; se ordena por (ticket,id), incluso cuando hay empate. Modelo de una fase de selección y entrada, con observación atómica y elección terminada; no demuestra por sí solo todo el algoritmo concurrente.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 PanaderiaSimulada.java MainPanaderia.java
// Ejecutar: java MainPanaderia

public class PanaderiaSimulada {
    private final int[] tickets;
    // Inicializa todos los participantes sin ticket activo.
    public PanaderiaSimulada(int n) { tickets = new int[n]; }
    // Consulta el mayor ticket visible durante la fase de elección simulada.
    public int observarMaximo() {
        int maximo = 0;
        for (int ticket : tickets) maximo = Math.max(maximo, ticket);
        return maximo;
    }
    // Asigna un ticket superior al máximo observado; distintas observaciones pueden producir empates.
    public void elegir(int id, int maximoObservado) { tickets[id] = maximoObservado + 1; }
    // Selecciona el menor ticket activo; recorrer por índice resuelve empates a favor del identificador menor.
    public int siguiente() {
        int elegido = -1;
        for (int i = 0; i < tickets.length; i++) {
            if (tickets[i] == 0) continue;
            if (elegido == -1 || tickets[i] < tickets[elegido]) elegido = i;
        }
        return elegido;
    }
    // Retira el ticket para indicar que el participante ya no compite por entrar.
    public void salir(int id) { tickets[id] = 0; }
}

// Salida esperada:
// Entra: 0
// Entra: 1
// Entra: 2
