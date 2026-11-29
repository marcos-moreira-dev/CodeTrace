// Tema:
// waitFor con límite evita esperar indefinidamente. El padre termina exclusivamente el hijo que creó, nunca procesos ajenos.
// Modalidad: ejecución real mediante API estándar de Java.
// Compilar: javac --release 21 -encoding UTF-8 Hijo.java Padre.java
// Ejecutar: java Padre

import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;


public class Padre {
    // Usar el ejecutable de la JVM actual evita depender de PATH o de un shell.
    // Configura el proceso de prueba que será supervisado.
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

    // Espera la terminación efectiva, incluso después de solicitar la destrucción del proceso.
    static void esperar(Process proceso) throws Exception {
        if (!proceso.waitFor(8, TimeUnit.SECONDS)) {
            proceso.destroyForcibly();
            proceso.waitFor(2, TimeUnit.SECONDS);
            throw new IllegalStateException("Tiempo agotado");
        }
    }

    // Utilidad para recuperar salidas acotadas de procesos exitosos; el caso de timeout no la necesita.
    static String salida(Process proceso) throws Exception {
        esperar(proceso); // Salidas de estos hijos son pequeñas y acotadas.
        if (proceso.exitValue() != 0) throw new IllegalStateException("Fallo del hijo");
        return new String(proceso.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
    }

    // Distingue expiración de la espera, solicitud de terminación y confirmación de que el hijo ya no está vivo.
    public static void main(String[] args) throws Exception {
        Process hijo = comando("Hijo").start();
        try {
            if (hijo.waitFor(300, TimeUnit.MILLISECONDS))
                throw new IllegalStateException("Hijo termino demasiado pronto");
            System.out.println("Tiempo agotado");
            // Solicita la terminación forzada del proceso creado por esta práctica; todavía hay que esperar su cierre.
            hijo.destroyForcibly();
            esperar(hijo);
            System.out.println("Hijo vivo: " + hijo.isAlive());
        } finally {
            if (hijo.isAlive()) hijo.destroyForcibly();
        }
    }
}

// Salida esperada:
// Tiempo agotado
// Hijo vivo: false
