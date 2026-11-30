// Tema:
// Modelo de leer-modificar-escribir: dos participantes leen el mismo valor y luego escriben sus resultados. Se pierde una actualización.
// Modalidad: modelo y ejecución controlada.
// Compilar: javac --release 21 -encoding UTF-8 IntercalacionIncremento.java
// Ejecutar: java IntercalacionIncremento



public class IntercalacionIncremento {
    // Representa una intercalación de instrucciones donde dos incrementos leen el mismo valor antes de escribir.
    public static void main(String[] args) throws Exception {
        int contador = 0;
        int lecturaA = contador;
        int lecturaB = contador;
        contador = lecturaA + 1;
        // La segunda escritura reemplaza el resultado de la primera en vez de acumular otro incremento.
        contador = lecturaB + 1;
        System.out.println("Esperado: 2");
        System.out.println("Observado: " + contador);
    }
}

// Salida esperada:
// Esperado: 2
// Observado: 1
