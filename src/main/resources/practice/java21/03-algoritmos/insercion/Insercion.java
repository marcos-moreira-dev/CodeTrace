// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Insercion.java
// Sin punto de entrada: solo compilar y reutilizar desde un cliente.
// Sin main: es una clase o interfaz para compilar y reutilizar.

public final class Insercion {
    // Ordena in situ ampliando un prefijo ordenado en cada iteración.
    public static void ordenar(int[] numeros) {
        for (int i = 1; i < numeros.length; i++) {
            int actual = numeros[i];
            int j = i - 1;
            // Desplaza únicamente claves mayores; conservar los iguales mantiene la estabilidad.
            while (j >= 0 && numeros[j] > actual) {
                numeros[j + 1] = numeros[j];
                j--;
            }
            // Coloca el elemento en el hueco que deja ordenado el prefijo ampliado.
            numeros[j + 1] = actual;
        }
    }
}

// Salida esperada:
//   (sin salida de consola; la comprobación termina correctamente)
