// Tema:
// join espera la terminación de otro hilo. Los trabajadores escriben en posiciones distintas y main lee después de ambos joins.
// Modalidad: ejecución real.
// Compilar: javac --release 21 -encoding UTF-8 JoinHilos.java
// Ejecutar: java JoinHilos

import java.util.concurrent.*;
import java.util.concurrent.atomic.*;
import java.util.concurrent.locks.*;

public class JoinHilos {
    // Espera la terminación con plazo y señala un fallo si el hilo continúa activo.
    static void esperar(Thread hilo) throws InterruptedException {
        hilo.join(3000);
        if (hilo.isAlive()) {
            hilo.interrupt();
            throw new IllegalStateException("Hilo no finalizado");
        }
    }

    // Distribuye dos cálculos entre trabajadores y reúne sus resultados después de que ambos terminan.
    public static void main(String[] args) throws Exception {
        int[] resultados = new int[2];
        Thread a = new Thread(() -> resultados[0] = 4);
        Thread b = new Thread(() -> resultados[1] = 9);
        a.start();
        b.start();
        // La finalización observada mediante join hace visibles al hilo principal las escrituras del trabajador.
        esperar(a);
        esperar(b);
        System.out.println(resultados[0] + resultados[1]);
    }
}

// Salida esperada:
// 13
