// Tema:
// Una traza de pila permite localizar el método que originó una excepción y sus llamadores. Se imprime solo la clase de excepción y nombres de métodos propios, no números de línea dependientes de la edición.
// Modalidad: ejecución real con JDK 21.
// Compilar: javac --release 21 -encoding UTF-8 TrazaExcepcion.java
// Ejecutar: java TrazaExcepcion

public class TrazaExcepcion {
    // Genera el fallo en el punto de origen de la cadena de llamadas.
    static void validar() { throw new IllegalStateException("Stock"); }
    // Añade un marco llamador para observar cómo se propaga la excepción.
    static void procesar() { validar(); }

    // Inspecciona la traza capturada y muestra la secuencia de métodos propios que condujo al error.
    public static void main(String[] args) throws Exception {
        try { procesar(); }
        catch (IllegalStateException e) {
            System.out.println(e.getClass().getSimpleName());
            for (StackTraceElement marco : e.getStackTrace())
                if (marco.getClassName().equals(TrazaExcepcion.class.getName()))
                    System.out.println(marco.getMethodName());
        }
    }
}

// Salida esperada:
// IllegalStateException
// validar
// procesar
// main
