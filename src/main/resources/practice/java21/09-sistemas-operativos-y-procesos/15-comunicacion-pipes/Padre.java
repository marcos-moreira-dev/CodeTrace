// Tema:
// Un padre escribe una solicitud en stdin del hijo y lee la respuesta desde stdout. Cerrar la escritura comunica fin de entrada.
// Modalidad: ejecución real mediante API estándar de Java.
// Compilar: javac --release 21 -encoding UTF-8 Hijo.java Padre.java
// Ejecutar: java Padre

import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;


public class Padre {
    // Usar el ejecutable de la JVM actual evita depender de PATH o de un shell.
    // Configura el proceso que actuará como receptor de solicitudes.
    static ProcessBuilder comando(String clase, String... args) {
        String ejecutable = Path.of(System.getProperty("java.home"), "bin",
                System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java").toString();
        java.util.ArrayList<String> comando = new java.util.ArrayList<>();
        comando.add(ejecutable);
        comando.add("-Dfile.encoding=UTF-8");
        comando.add("-cp");
        comando.add(System.getProperty("java.class.path"));
        comando.add(clase);
        for (String arg : args) comando.add(arg);
        return new ProcessBuilder(comando);
    }

    // Acota la espera de terminación para que el intercambio no bloquee indefinidamente al padre.
    static void esperar(Process proceso) throws Exception {
        if (!proceso.waitFor(8, TimeUnit.SECONDS)) {
            proceso.destroyForcibly();
            proceso.waitFor(2, TimeUnit.SECONDS);
            throw new IllegalStateException("Tiempo agotado");
        }
    }

    // Recupera la respuesta acotada tras comprobar la terminación del hijo.
    static String salida(Process proceso) throws Exception {
        esperar(proceso); // Salidas de estos hijos son pequeñas y acotadas.
        if (proceso.exitValue() != 0) throw new IllegalStateException("Fallo del hijo");
        return new String(proceso.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }

    // Realiza una comunicación bidireccional mediante los flujos estándar del proceso hijo.
    public static void main(String[] args) throws Exception {
        Process hijo = comando("Hijo").start();
        try {
            // El flujo de salida visto desde el padre alimenta stdin del hijo; cerrarlo comunica fin de entrada.
            try (var entradaHijo = hijo.getOutputStream()) {
                entradaHijo.write("5\n".getBytes(StandardCharsets.UTF_8));
            }
            System.out.print(salida(hijo));
        } finally {
            if (hijo.isAlive()) hijo.destroyForcibly();
        }
    }
}

// Salida esperada:
// Respuesta: 15
