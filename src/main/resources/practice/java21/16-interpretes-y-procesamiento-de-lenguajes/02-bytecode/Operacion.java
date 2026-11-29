// Tema:
// javap desensambla bytecode de una clase compilada. Las instrucciones de la JVM no son instrucciones físicas del procesador.
// Modalidad: ejecución real con el JDK.
// Compilar: javac --release 21 -encoding UTF-8 Operacion.java
// Ejecutar: java Operacion
// Inspeccionar: javap -c -p Operacion (buscar iload, iadd e ireturn en sumar).

public class Operacion {
    // Ofrece una operación corta para observar la carga de operandos, la suma y el retorno en bytecode.
    static int sumar(int a, int b) {
        return a + b;
    }

    // Ejecuta la operación cuya representación intermedia se inspecciona mediante javap.
    public static void main(String[] args) throws Exception {
        System.out.println(sumar(3, 5));
    }
}

// Salida esperada:
// 8
