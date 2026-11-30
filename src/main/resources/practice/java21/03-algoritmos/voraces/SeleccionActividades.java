// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . SeleccionActividades.java
// Ejecutar: java -cp . codetrace.practica.actividades.SeleccionActividades

package codetrace.practica.actividades;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Cliente de selección voraz de intervalos no solapados.
 *
 * <p>El algoritmo toma primero la actividad que termina antes y repite
 * con el próximo intervalo compatible. Para maximizar la CANTIDAD de
 * actividades, ese criterio admite prueba de intercambio; no debe
 * extenderse sin prueba a otros objetivos como ingresos ponderados.
 *
 * <p>Ordenar cuesta O(n log n), el barrido O(n) y la selección O(n)
 * memoria en este diseño. Los intervalos son semiabiertos [inicio, fin).
 */
public final class SeleccionActividades {
    // Representa una actividad mediante su intervalo semiabierto de tiempo.
    record Intervalo(int inicio, int fin) {
        // Rechaza actividades de duración nula o negativa.
        Intervalo {
            if (inicio >= fin) throw new IllegalArgumentException("Intervalo vacío");
        }
    }

    // Maximiza la cantidad de intervalos compatibles mediante el criterio de finalización más temprana.
    static List<Intervalo> seleccionar(Intervalo[] entrada) {
        Intervalo[] ordenados = entrada.clone();
        // Ordena por tiempo de fin para dejar el máximo espacio posible a las actividades posteriores.
        Arrays.sort(ordenados, Comparator.comparingInt(Intervalo::fin));
        List<Intervalo> salida = new ArrayList<>();
        int ultimoFin = Integer.MIN_VALUE;
        for (Intervalo actual : ordenados) {
            // Acepta únicamente actividades compatibles con la última seleccionada.
            if (actual.inicio() >= ultimoFin) {
                salida.add(actual);
                ultimoFin = actual.fin();
            }
        }
        return List.copyOf(salida);
    }

    // Muestra la selección de actividades no solapadas en una agenda de ejemplo.
    public static void main(String[] args) {
        Intervalo[] agenda = {new Intervalo(1, 4), new Intervalo(3, 5),
                new Intervalo(0, 6), new Intervalo(5, 7), new Intervalo(8, 9),
                new Intervalo(5, 9)};
        System.out.println(seleccionar(agenda));
    }
}

// Salida esperada:
//   [Intervalo[inicio=1, fin=4], Intervalo[inicio=5, fin=7], Intervalo[inicio=8, fin=9]]
