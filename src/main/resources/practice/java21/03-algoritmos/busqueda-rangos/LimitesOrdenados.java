// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . LimitesOrdenados.java MainLimitesOrdenados.java
// Ejecutar: java -cp . codetrace.practica.algoritmos.limites.MainLimitesOrdenados

package codetrace.practica.algoritmos.limites;

/**
 * lowerBound: primer indice a[i]>=objetivo.
 * upperBound: primer indice a[i]>objetivo.
 * Ambos devuelven una POSICION DE INSERCION en [0,n], no -1.
 * Precondicion: arreglo ordenado ascendentemente (con repetidos).
 * Comparaciones O(log n), memoria O(1).
 */
public final class LimitesOrdenados{
    private LimitesOrdenados(){}
    // Localiza la primera posición cuyo valor no es menor que x, o n si no existe.
    public static int lowerBound(int[] a,int x){
        int lo=0,hi=a.length;
        while(lo<hi){
            int m=lo+(hi-lo)/2;
            // Los índices hasta m no pueden ser el límite inferior; conserva el intervalo de búsqueda restante.
            if(a[m]<x)lo=m+1;
            else hi=m;
        }
        return lo;
    }
    // Localiza la primera posición cuyo valor supera estrictamente a x.
    public static int upperBound(int[] a,int x){
        int lo=0,hi=a.length;
        while(lo<hi){
            int m=lo+(hi-lo)/2;
            // Descarta también las coincidencias para encontrar el extremo exclusivo del rango.
            if(a[m]<=x)lo=m+1;
            else hi=m;
        }
        return lo;
    }
}

// Salida esperada:
//   Valor 3: [1, 4)
//   Insertar 4 en indice: 4
