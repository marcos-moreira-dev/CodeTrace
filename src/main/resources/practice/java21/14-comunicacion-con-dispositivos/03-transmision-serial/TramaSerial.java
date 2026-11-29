// Tema:
// Trama UART 8E1: inicio 0, ocho bits de datos menos significativo primero, paridad par y parada 1. Modelo lógico, sin voltajes ni temporización.
// Modalidad: modelo teórico; no controla hardware.
// Compilar: javac --release 21 -encoding UTF-8 TramaSerial.java
// Ejecutar: java TramaSerial

public class TramaSerial {
    // Construye la representación lógica de una trama UART 8E1 a partir de un octeto.
    public static void main(String[] args) {
        int dato = 0x53;
        StringBuilder trama = new StringBuilder("0");
        // Transmite los ocho bits de datos empezando por el menos significativo.
        for (int i = 0; i < 8; i++) trama.append((dato >>> i) & 1);
        // Añade el bit de paridad para obtener un número total de unos par.
        trama.append(Integer.bitCount(dato) % 2);
        // El bit de parada cierra la trama; el receptor puede reconocer el final de la unidad.
        trama.append('1');
        System.out.println(trama);
        System.out.println("Bits: " + trama.length());
    }
}

// Salida esperada:
// 01100101001
// Bits: 11
