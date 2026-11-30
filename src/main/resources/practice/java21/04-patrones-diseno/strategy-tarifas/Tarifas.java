// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Tarifas de inscripción al torneo según la categoría.
// Patrón strategy-tarifas: Elegir entre reglas de cálculo intercambiables.
// Glosario: Inscripción: registro de un equipo para competir.
// Compilar: javac --release 21 -encoding UTF-8 -d . EstrategiaTarifa.java MainTarifas.java Tarifas.java
// Ejecutar: java -cp . codetrace.practica.tarifas.MainTarifas
package codetrace.practica.tarifas;

/** Dos estrategias intercambiables para el mismo contrato. */
public final class Tarifas {
    private Tarifas() {}

    // Proporciona una estrategia que conserva el subtotal sin modificaciones.
    public static EstrategiaTarifa normal() {
        return subtotal -> subtotal;
    }

    // Construye una política parametrizada por la fracción de descuento.
    public static EstrategiaTarifa descuento(double fraccion) {
        if (fraccion < 0 || fraccion > 1) throw new IllegalArgumentException("Descuento");
        return subtotal -> subtotal * (1 - fraccion);
    }
}

// Salida esperada:
//   100.0
//   85.0
