// Tema:
// Canal simulado: el emisor agrega delimitador de línea y el receptor acumula fragmentos hasta recibirlo. Un límite evita crecimiento indefinido. Solo se entregan arreglos de bytes.
// Modalidad: modelo teórico; no controla hardware.
// Compilar: javac --release 21 -encoding UTF-8 CanalBytesSimulado.java Emisor.java Receptor.java MainSerial.java
// Ejecutar: java MainSerial

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

public class Receptor {
    // Conserva los bytes de una trama incompleta entre recepciones sucesivas.
    private final ByteArrayOutputStream pendiente = new ByteArrayOutputStream();
    // Reconstruye los mensajes a partir de fragmentos del flujo serial.
    public void recibir(byte[] fragmento) {
        for (byte b : fragmento) {
            // El delimitador marca el fin del mensaje, permite emitirlo y reiniciar el acumulador.
            if (b == '\n') {
                System.out.println(pendiente.toString(StandardCharsets.US_ASCII));
                pendiente.reset();
            } else {
                // Limita la longitud de la trama para que una secuencia sin delimitador no consuma memoria indefinidamente.
                if (pendiente.size() >= 16) {
                    pendiente.reset();
                    throw new IllegalArgumentException("Trama larga");
                }
                pendiente.write(b);
            }
        }
    }
}

// Salida esperada:
// TEMP25
// OK
