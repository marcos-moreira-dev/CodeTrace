// Tema:
// Señal seno muestreada a intervalos uniformes. Ejemplo de 2 Hz con 8 muestras por segundo: cuatro muestras por ciclo; redondeamos solo al imprimir.
// Modalidad: ejecución real con datos locales.
// Compilar: javac --release 21 -encoding UTF-8 MuestreoSeno.java
// Ejecutar: java MuestreoSeno

public class MuestreoSeno {
    // Muestrea un ciclo de seno de 2 Hz con una tasa de 8 Hz para ilustrar el paso de tiempo continuo a discreto.
    public static void main(String[] args) throws Exception {
        int frecuencia = 2, tasa = 8;
        for (int n = 0; n < 4; n++) {
            // Cada índice de muestra corresponde al instante n dividido por la tasa de muestreo.
            double t = (double) n / tasa;
            // Evalúa la señal en ese instante; el redondeo posterior solo facilita su visualización.
            double amplitud = Math.sin(2 * Math.PI * frecuencia * t);
            System.out.println(Math.round(amplitud));
        }
    }
}

// Salida esperada:
// 0
// 1
// 0
// -1
