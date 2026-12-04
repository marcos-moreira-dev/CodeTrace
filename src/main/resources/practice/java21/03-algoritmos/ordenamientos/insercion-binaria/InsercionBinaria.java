// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar desde COPIA de java21: javac --release 21 -encoding UTF-8 -d "$env:TEMP\ct-curso-java" (Get-ChildItem -Recurse -Filter *.java).FullName
// Ejecutar: java -cp "$env:TEMP\ct-curso-java" codetrace.practica.algoritmos.insercionbinaria.MainInsercionBinaria

package codetrace.practica.algoritmos.insercionbinaria;

/**
 * Insertion Sort con busqueda binaria de la POSICION de insercion.
 * upperBound permite insertar DESPUES de claves iguales y mantener
 * estabilidad. Comparaciones O(n log n), movimientos O(n²);
 * tiempo total sigue siendo O(n²) en el peor caso y auxiliar O(1).
 */
public final class InsercionBinaria {
    private InsercionBinaria() {}

    public static void ordenar(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int clave = a[i];
            int izquierda = 0;
            int derecha = i;
            while (izquierda < derecha) {
                int medio = izquierda + (derecha - izquierda) / 2;
                if (a[medio] <= clave) {
                    izquierda = medio + 1;
                } else {
                    derecha = medio;
                }
            }
            // Desplazar el prefijo abre espacio para la clave.
            for (int j = i; j > izquierda; j--) {
                a[j] = a[j - 1];
            }
            a[izquierda] = clave;
        }
    }
}

/*
 * CodeTrace | EJEMPLO DE CONSOLA (practica)
 * 
 * Ejemplo en consola (PowerShell; desde la carpeta del lenguaje):
 *   $out=Join-Path $env:TEMP "ct-practica-java"
 *   New-Item -ItemType Directory -Force -Path $out | Out-Null
 *   javac --release 21 -encoding UTF-8 -d $out (Get-ChildItem -Recurse -Filter *.java).FullName
 *   java -cp $out codetrace.practica.algoritmos.insercionbinaria.MainInsercionBinaria
 * Nota: InsercionBinaria.java es un componente; la salida corresponde al cliente MainInsercionBinaria.java.
 * Salida esperada:
 *   Insercion binaria: [1, 2, 3, 3, 5]
 * CodeTrace | FIN EJEMPLO DE CONSOLA
 */
