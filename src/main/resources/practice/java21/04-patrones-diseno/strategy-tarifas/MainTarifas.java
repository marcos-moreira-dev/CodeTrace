// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Tarifas de inscripción al torneo según la categoría.
// Patrón strategy-tarifas: Elegir entre reglas de cálculo intercambiables.
// Glosario: Inscripción: registro de un equipo para competir.
// Compilar: javac --release 21 -encoding UTF-8 -d . EstrategiaTarifa.java MainTarifas.java Tarifas.java
// Ejecutar: java -cp . codetrace.practica.tarifas.MainTarifas
package codetrace.practica.tarifas;

/**
 * Cliente del patrón Strategy usando una interfaz funcional.
 *
 * <p>Un sistema de cobros tiene reglas intercambiables de cálculo. En vez
 * de multiplicar condicionales dentro del cliente, se selecciona una
 * estrategia que cumple el contrato. Java permite implementar ese contrato
 * tanto con clases tradicionales como con lambdas.
 *
 * <p>Roles: EstrategiaTarifa = contrato; Tarifas = proveedores concretos;
 * MainTarifas = cliente que elige el comportamiento. No hay MVC porque no
 * existe una interfaz visual o controlador independiente que lo justifique.
 */
public final class MainTarifas {
    // Contexto de cálculo: delega el importe final a la estrategia recibida.
    static double cobrar(double subtotal, EstrategiaTarifa estrategia) {
        return estrategia.total(subtotal);
    }

    // Intercambia dos políticas de cobro sobre el mismo subtotal sin modificar el contexto.
    public static void main(String[] args) {
        System.out.println(cobrar(100.0, Tarifas.normal()));
        System.out.println(cobrar(100.0, Tarifas.descuento(0.15)));
    }
}

/*
 * Salida esperada de consola:
 *   100.0
 *   85.0
 * El primer importe usa la tarifa normal; el segundo aplica 15 % de descuento.
 */

