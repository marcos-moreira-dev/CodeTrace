// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . BurbujaOptimizada.java MainBurbuja.java
// Ejecutar: java codetrace.practica.algoritmos.burbuja.MainBurbuja
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.algoritmos.burbuja;

/**
 * Bubble Sort optimizado por frontera del ultimo intercambio.
 * Invariante: tras una pasada, el sufijo posterior al ultimo
 * intercambio ya esta ordenado. Intercambia SOLO ante > y por ello
 * conserva el orden relativo de claves iguales (estable).
 * Mejor Θ(n), promedio/peor Θ(n²), auxiliar Θ(1).
 */
public final class BurbujaOptimizada {
    private BurbujaOptimizada() {}
    // Ordena in situ y devuelve la cantidad de comparaciones realizadas.
    public static int ordenar(int[] a) {
        int comparaciones=0, limite=a.length;
        while(limite>1){
            int ultimo=0;
            for(int j=1;j<limite;j++){
                comparaciones++;
                // Solo intercambia inversiones estrictas, por lo que conserva el orden de claves iguales.
                if(a[j-1]>a[j]){
                    int v=a[j-1];a[j-1]=a[j];a[j]=v;
                    ultimo=j;
                }
            }
            // El sufijo posterior al último intercambio ya no necesita comparaciones. Cero termina el algoritmo.
            limite=ultimo;
        }
        return comparaciones;
    }
}

// Salida esperada:
//   Ordenado: [1, 2, 3, 4, 5]
//   Comparaciones: mejor=4, peor=10
