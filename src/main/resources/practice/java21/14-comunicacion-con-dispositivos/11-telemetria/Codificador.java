// Tema:
// Telemetría binaria: marcador 0x7e, longitud fija 4, id y medición short big-endian, checksum de suma módulo 256. El decodificador conserva fragmentos y rechaza longitud y checksum incorrectos; no es autenticación ni protocolo industrial.
// Modalidad: modelo teórico; no controla hardware.
// Compilar: javac --release 21 -encoding UTF-8 TramaMedicion.java Codificador.java Decodificador.java MainTelemetria.java
// Ejecutar: java MainTelemetria

import java.nio.ByteBuffer;

public class Codificador {
    // Serializa la medición en una trama de siete bytes con cabecera, carga y comprobación de integridad.
    public static byte[] codificar(TramaMedicion trama) {
        ByteBuffer b = ByteBuffer.allocate(7);
        // El marcador identifica el comienzo, la longitud describe cuatro bytes de carga y los short se escriben en big-endian.
        b.put((byte) 0x7e).put((byte) 4).putShort(trama.id()).putShort(trama.valor());
        b.put((byte) checksum(b.array()));
        return b.array();
    }
    // Suma longitud y carga como octetos sin signo, excluyendo marcador y checksum.
    public static int checksum(byte[] b) {
        int suma = 0;
        for (int i = 1; i < 6; i++) suma += b[i] & 255;
        return suma & 255;
    }
}

// Salida esperada:
// 3: 25
// Checksum invalido
