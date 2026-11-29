// Tema:
// Planificación no expulsiva: un valor mayor indica prioridad mayor. Aging aumenta la prioridad por espera; puede reducir inanición, no garantizar ausencia bajo cualquier carga.
// Modalidad: modelo teórico; no reproduce el kernel real.
// Compilar: javac --release 21 -encoding UTF-8 ProcesoSimulado.java Prioridades.java Aging.java MainPrioridades.java
// Ejecutar: java MainPrioridades

public class Aging {
    // Simula prioridades no expulsivas ajustadas por el tiempo de espera de cada proceso listo.
    public static void ejecutar(ProcesoSimulado[] p) {
        boolean[] terminado = new boolean[p.length];
        int reloj = 0, pendientes = p.length;
        while (pendientes > 0) {
            int mejor = -1, valor = Integer.MIN_VALUE;
            for (int i = 0; i < p.length; i++) {
                if (terminado[i] || p[i].llegada() > reloj) continue;
                // Suma el tiempo transcurrido desde la llegada a la prioridad base, favoreciendo trabajos que llevan esperando.
                int efectiva = p[i].prioridad() + (reloj - p[i].llegada());
                if (mejor == -1 || efectiva > valor) {
                    mejor = i;
                    valor = efectiva;
                }
            }
            // La ausencia de procesos listos deja la CPU ociosa durante una unidad.
            if (mejor == -1) { reloj++; continue; }
            System.out.print(p[mejor].id());
            // Ejecuta la ráfaga completa antes de reevaluar las prioridades.
            reloj += p[mejor].duracion();
            terminado[mejor] = true;
            pendientes--;
        }
        System.out.println();
    }
}

// Salida esperada:
// Fija: ACB
// Aging: ABC
