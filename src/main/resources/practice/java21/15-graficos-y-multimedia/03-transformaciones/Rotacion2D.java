// Tema:
// En coordenadas cartesianas, la matriz de rotación antihoraria usa coseno y seno. Los resultados de punto flotante se redondean para esta rotación de 90 grados.
// Modalidad: modelo teórico.
// Compilar: javac --release 21 -encoding UTF-8 Rotacion2D.java
// Ejecutar: java Rotacion2D

public class Rotacion2D {
    // Gira un punto 90 grados en sentido antihorario alrededor del origen cartesiano.
    public static void main(String[] args) throws Exception {
        double angulo = Math.toRadians(90);
        double x = 2, y = 1;
        // Aplica la primera fila de la matriz de rotación; la segunda calcula la nueva coordenada vertical.
        double nuevoX = Math.cos(angulo) * x - Math.sin(angulo) * y;
        double nuevoY = Math.sin(angulo) * x + Math.cos(angulo) * y;
        System.out.println(Math.round(nuevoX) + " " + Math.round(nuevoY));
    }
}

// Salida esperada:
// -1 2
