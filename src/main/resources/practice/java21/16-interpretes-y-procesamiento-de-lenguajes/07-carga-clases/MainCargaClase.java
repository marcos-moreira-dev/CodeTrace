// Tema:
// Class.forName con initialize=false localiza/carga la clase sin solicitar inicialización. La segunda llamada con true inicializa; el bloque static solo se ejecuta una vez por cargador.
// Modalidad: ejecución real con el JDK.
// Compilar: javac --release 21 -encoding UTF-8 ClaseEjemplo.java MainCargaClase.java
// Ejecutar: java MainCargaClase

public class MainCargaClase {
    // Distingue carga e inicialización de una clase usando el mismo cargador.
    public static void main(String[] args) throws Exception {
        ClassLoader cargador = MainCargaClase.class.getClassLoader();
        // Solicita la clase sin ejecutar todavía su inicializador estático.
        Class<?> clase = Class.forName("ClaseEjemplo", false, cargador);
        // La clase ya puede identificarse antes de que su inicializador produzca efectos.
        System.out.println("Cargada: " + clase.getSimpleName());
        Class.forName("ClaseEjemplo", true, cargador);
        Class.forName("ClaseEjemplo", true, cargador);
        // Las dos solicitudes de inicialización anteriores producen una sola ejecución del bloque estático.
        System.out.println("Fin");
    }
}

// Salida esperada:
// Cargada: ClaseEjemplo
// Inicializada
// Fin
