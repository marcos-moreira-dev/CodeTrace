// Tema:
// Algoritmo del banquero: simular una secuencia de finalización con recursos disponibles, asignación y necesidad restante. Si todos pueden terminar, el estado es seguro; inseguro no significa que ya exista deadlock.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 Banquero.java MainBanquero.java
// Ejecutar: java MainBanquero

public class Banquero {
    // Comprueba si existe una secuencia de finalización que satisface todas las necesidades restantes.
    public static boolean seguro(int[] disponible, int[][] asignado, int[][] necesidad) {
        // Simula los recursos que podrían quedar disponibles sin modificar las asignaciones reales.
        int[] trabajo = disponible.clone();
        boolean[] terminado = new boolean[asignado.length];
        int pendientes = terminado.length;
        while (pendientes > 0) {
            boolean progreso = false;
            for (int i = 0; i < terminado.length; i++) {
                if (terminado[i]) continue;
                // Comprueba si cada recurso necesario para que el proceso termine cabe en la disponibilidad simulada.
                boolean alcanza = true;
                for (int r = 0; r < trabajo.length; r++)
                    if (necesidad[i][r] > trabajo[r]) alcanza = false;
                // Pospone este candidato hasta que otros procesos liberen recursos.
                if (!alcanza) continue;
                // Al terminar, el proceso devuelve todos sus recursos asignados.
                for (int r = 0; r < trabajo.length; r++) trabajo[r] += asignado[i][r];
                terminado[i] = true;
                pendientes--;
                progreso = true;
            }
            // Si ningún proceso pendiente puede terminar, no se ha encontrado una secuencia segura.
            if (!progreso) return false;
        }
        return true;
    }
}

// Salida esperada:
// Seguro: true
// Seguro: false
