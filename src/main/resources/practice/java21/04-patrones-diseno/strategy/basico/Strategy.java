// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Reglas de descuento en la inscripción del torneo.
// Patrón strategy: Intercambiar la política de cálculo sin alterar el cliente.
// Glosario: Torneo: competición de varias partidas entre equipos.
// Compilar: javac --release 21 -encoding UTF-8 -d . Descuento.java MainStrategy.java Strategy.java
// Ejecutar: java -cp . MainStrategy

/**
 * Contexto del patrón Strategy: delega una regla de negocio.
 *
 * Un @FunctionalInterface con un único método abstracto admite
 * expresiones lambda y referencias a métodos de Java 21.
 */
public final class Strategy {
    // Valida el subtotal y delega el cálculo a la estrategia elegida por el cliente.
    public static double cobrar(double total, Descuento estrategia) {
        if (total < 0) throw new IllegalArgumentException("Subtotal");
        return estrategia.aplicar(total);
    }
}

// Salida esperada:
//   Normal: 100.0
//   Fidelidad: 90.0
