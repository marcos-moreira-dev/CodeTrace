// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . InsercionBinaria.java MainInsercionBinaria.java
// Ejecutar: java -cp . codetrace.practica.algoritmos.insercionbinaria.MainInsercionBinaria

package codetrace.practica.algoritmos.insercionbinaria;

/**
 * Insertion Sort con busqueda binaria de la POSICION de insercion.
 * upperBound permite insertar DESPUES de claves iguales y mantener
 * estabilidad. Comparaciones O(n log n), movimientos O(n²);
 * tiempo total sigue siendo O(n²) en el peor caso y auxiliar O(1).
 */
public final class InsercionBinaria{
    private InsercionBinaria(){}
    // Ordena por inserción usando búsqueda binaria para localizar el hueco dentro del prefijo ordenado.
    public static void ordenar(int[] a){
        for(int i=1;i<a.length;i++){
            int clave=a[i],lo=0,hi=i;
            while(lo<hi){
                int medio=lo+(hi-lo)/2;
                // Busca el límite superior para insertar después de claves iguales.
                if(a[medio]<=clave)lo=medio+1;
                else hi=medio;
            }
            // Desplaza las posiciones necesarias; la búsqueda logarítmica no elimina este costo lineal.
            for(int j=i;j>lo;j--)a[j]=a[j-1];
            a[lo]=clave;
        }
    }
}

// Salida esperada:
//   Insercion binaria: [1, 2, 3, 3, 5]
