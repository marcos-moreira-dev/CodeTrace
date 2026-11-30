// Tema:
// Las pruebas basadas en propiedades generan muchos casos reproducibles. Una inversión debe preservar longitud y aplicar dos veces la operación debe devolver el arreglo original; la semilla permite repetir el fallo.
// Modalidad: ejecución real con JDK 21.
// Compilar: javac --release 21 -encoding UTF-8 PruebaPropiedades.java
// Ejecutar: java PruebaPropiedades

import java.util.Arrays;
import java.util.Random;

public class PruebaPropiedades {
    // Operación bajo prueba que produce una copia en orden inverso.
    static int[] invertir(int[] datos) {
        int[] copia = new int[datos.length];
        for (int i = 0; i < datos.length; i++) copia[i] = datos[datos.length - 1 - i];
        return copia;
    }

    // Genera cien entradas para verificar propiedades que deben cumplirse en todos los casos.
    public static void main(String[] args) throws Exception {
        // La semilla fija permite repetir un caso generado cuando se detecta un fallo.
        Random azar = new Random(21);
        for (int caso = 0; caso < 100; caso++) {
            int[] datos = new int[azar.nextInt(20)];
            for (int i = 0; i < datos.length; i++) datos[i] = azar.nextInt();
            int[] invertido = invertir(datos);
            // Comprueba preservación de longitud e involución: invertir dos veces recupera la entrada.
            if (invertido.length != datos.length || !Arrays.equals(datos, invertir(invertido)))
                throw new AssertionError("Caso " + caso);
            // Comprueba además la correspondencia de posiciones de la inversión.
            for (int i = 0; i < datos.length; i++)
                if (invertido[i] != datos[datos.length - 1 - i]) throw new AssertionError("Posicion");
        }
        System.out.println("Propiedades: 100 casos OK");
    }
}

// Salida esperada:
// Propiedades: 100 casos OK
