// Tema:
// Java copia el valor de cada argumento. Cambiar una variable de parámetro no cambia la
// variable del llamador; modificar el objeto compartido sí puede observarse.
// Modalidad: ejecución Java real.
// Compilar: javac --release 21 -encoding UTF-8 PasoPorValor.java
// Ejecutar: java PasoPorValor

public class PasoPorValor {
// Recibe copias del entero y de la referencia; reasignar parámetros no cambia las variables originales.
static void cambiar(int valor, int[] datos) {
        valor = 9;
        // La copia de la referencia sigue identificando el objeto compartido, que sí puede modificarse.
        datos[0] = 9;
        datos = new int[]{100};
    }

    // Verifica que la modificación del arreglo es observable, pero la del parámetro entero no.
    public static void main(String[] args) {
        int n = 3;
        int[] datos = {3};
        cambiar(n, datos);
        System.out.println(n);
        System.out.println(datos[0]);
    }
}

// Salida esperada:
// 3
// 9
