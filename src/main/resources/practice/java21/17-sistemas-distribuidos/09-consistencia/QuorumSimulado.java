// Tema:
// Con N réplicas fijas, R+W>N implica intersección entre cualquier conjunto de lectura y escritura. Leemos la mayor versión confirmada de un modelo con escritor único, sin conflictos. La intersección sola no garantiza consenso ni linealizabilidad.
// Modalidad: modelo teórico; nodos y transporte simulados en una JVM.
// Compilar: javac --release 21 -encoding UTF-8 QuorumSimulado.java
// Ejecutar: java QuorumSimulado

public class QuorumSimulado {
    // Ilustra la intersección de quórums para tres réplicas, dos escrituras y dos lecturas.
    public static void main(String[] args) {
        int n = 3, r = 2, w = 2;
        int[] versiones = {2, 2, 1};
        int[] valores = {20, 20, 10};
        // Consulta dos réplicas, incluida una que aún conserva una versión anterior.
        int[] lectura = {1, 2};
        int mejor = lectura[0];
        // Selecciona la mayor versión de las respuestas recibidas bajo los supuestos del modelo.
        for (int i : lectura) if (versiones[i] > versiones[mejor]) mejor = i;
        System.out.println("Interseccion: " + (r + w > n));
        System.out.println("Valor: " + valores[mejor]);
    }
}

// Salida esperada:
// Interseccion: true
// Valor: 20
