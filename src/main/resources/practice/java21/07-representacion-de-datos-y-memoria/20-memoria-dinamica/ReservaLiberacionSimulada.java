// Tema:
// Un arreglo representa unidades de memoria: cero indica libre y un identificador indica
// ocupado. Reservar y liberar aquí solo cambia el modelo, no llama a malloc/free.
// Modalidad: simulación conceptual; no administra memoria real.
// Compilar: javac --release 21 -encoding UTF-8 ReservaLiberacionSimulada.java
// Ejecutar: java ReservaLiberacionSimulada

public class ReservaLiberacionSimulada {
    // Modela la reserva y liberación de una región mediante un mapa de ocupación.
    public static void main(String[] args) {
        int[] memoria = new int[6];
        // Marca tres unidades contiguas como ocupadas por el mismo identificador.
        for (int i = 1; i < 4; i++) memoria[i] = 1;
        System.out.println(java.util.Arrays.toString(memoria));
        // Libera todas las unidades asociadas a ese identificador, restaurando su estado libre.
        for (int i = 0; i < memoria.length; i++) {
            if (memoria[i] == 1) memoria[i] = 0;
        }
        System.out.println(java.util.Arrays.toString(memoria));
    }
}

// Salida esperada:
// [0, 1, 1, 1, 0, 0]
// [0, 0, 0, 0, 0, 0]
