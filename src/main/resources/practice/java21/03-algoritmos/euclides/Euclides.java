// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . Euclides.java
// Sin punto de entrada: solo compilar y reutilizar desde un cliente.
// Sin main: es una clase o interfaz para compilar y reutilizar.

public final class Euclides {
    private Euclides() {}

    // Calcula el máximo común divisor de dos enteros no negativos mediante la identidad de Euclides.
    public static int mcd(int a, int b) {
        if (a < 0 || b < 0) throw new IllegalArgumentException("Usa enteros no negativos");
        while (b != 0) {
            // Sustituir (a,b) por (b,a mod b) conserva sus divisores comunes y reduce el segundo operando.
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }
}

// Salida esperada:
//   (sin salida de consola; la comprobación termina correctamente)
