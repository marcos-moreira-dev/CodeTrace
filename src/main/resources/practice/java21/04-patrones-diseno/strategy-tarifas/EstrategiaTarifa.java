// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Tarifas de inscripción al torneo según la categoría.
// Patrón strategy-tarifas: Cambiar la política de cálculo sin modificar el cliente.
// Glosario: Inscripción: registro de un participante o equipo al torneo.
// Compilar: javac --release 21 -encoding UTF-8 -d . EstrategiaTarifa.java MainTarifas.java Tarifas.java
// Ejecutar: java -cp . codetrace.practica.tarifas.MainTarifas
package codetrace.practica.tarifas;

/** Contrato del cálculo, independiente de quien lo utilice. */
@FunctionalInterface
public interface EstrategiaTarifa {
    // Define la operación de cálculo que todas las políticas de tarifa deben ofrecer.
    double total(double subtotal);
}

// Salida esperada:
//   100.0
//   85.0
