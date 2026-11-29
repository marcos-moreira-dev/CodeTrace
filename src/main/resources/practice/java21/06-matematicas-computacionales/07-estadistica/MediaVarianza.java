// Tema:
// La media resume el centro; la varianza poblacional promedia las distancias
// cuadráticas respecto de esa media. Se supone un conjunto no vacío.
// Modalidad: algoritmo ejecutable.
// Compilar: javac --release 21 -encoding UTF-8 MediaVarianza.java
// Ejecutar: java MediaVarianza

public class MediaVarianza {
    // Resume el centro y la dispersión de una población numérica pequeña.
    public static void main(String[] args) {
        double[] datos = {2, 4, 6, 8};
        double suma = 0;
        for (double x : datos) suma += x;
        // Obtiene el centro aritmético antes de medir las desviaciones respecto de él.
        double media = suma / datos.length;
        double cuadrados = 0;
        // Elevar las desviaciones al cuadrado evita cancelaciones y da mayor peso a las grandes desviaciones.
        for (double x : datos) cuadrados += (x - media) * (x - media);
        System.out.println("Media: " + media);
        // Divide por N porque calcula la varianza poblacional, no la estimación muestral corregida.
        System.out.println("Varianza: " + cuadrados / datos.length);
    }
}

// Salida esperada:
// Media: 5.0
// Varianza: 5.0
