// Tema:
// java.util.logging distingue niveles y permite elegir el destino. Un StreamHandler con Formatter propio evita fechas y detalles variables en la prueba. Se desactiva el handler padre para no duplicar registros.
// Modalidad: ejecución real con JDK 21.
// Compilar: javac --release 21 -encoding UTF-8 RegistroJul.java
// Ejecutar: java RegistroJul

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.logging.*;

public class RegistroJul {
    // Configura un canal de diagnóstico que filtra niveles y captura mensajes con un formato reproducible.
    public static void main(String[] args) throws Exception {
        Logger log = Logger.getLogger("practica.registro");
        log.setUseParentHandlers(false);
        // El logger descarta eventos de nivel inferior a INFO antes de enviarlos al handler.
        log.setLevel(Level.INFO);
        ByteArrayOutputStream destino = new ByteArrayOutputStream();
        StreamHandler handler = new StreamHandler(destino, new Formatter() {
            // Define una representación estable que conserva gravedad y mensaje sin marcas temporales.
            public String format(LogRecord r) { return r.getLevel().getName() + ": " + r.getMessage() + "\n"; }
        });
        handler.setEncoding("UTF-8");
        // Aplica también el umbral al destino que recibe los eventos.
        handler.setLevel(Level.INFO);
        log.addHandler(handler);
        try {
            log.fine("Detalle");
            log.info("Pedido recibido");
            log.warning("Stock bajo");
            // Fuerza la entrega de los registros acumulados antes de inspeccionar la salida.
            handler.flush();
            System.out.print(destino.toString(StandardCharsets.UTF_8));
        } finally { log.removeHandler(handler); handler.close(); }
    }
}

// Salida esperada:
// INFO: Pedido recibido
// WARNING: Stock bajo
