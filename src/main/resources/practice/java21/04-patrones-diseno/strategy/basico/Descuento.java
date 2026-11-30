// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Reglas de descuento en la inscripción del torneo.
// Patrón strategy: Intercambiar la política de cálculo sin alterar el cliente.
// Glosario: Torneo: competición de varias partidas entre equipos.
// Este archivo define exactamente un tipo reutilizable, sin main.
// Compilar: javac --release 21 -encoding UTF-8 -d . Descuento.java MainStrategy.java Strategy.java
// Ejecutar: java -cp . MainStrategy

/** Ejemplo de consola: ejecutar MainStrategy; salida esperada: Normal: 100.0; Fidelidad: 90.0. */

/** Estrategia intercambiable: puede implementarse con una lambda. */
@FunctionalInterface
public interface Descuento {
    // Contrato de la política de descuento, independiente del contexto que la invoca.
    double aplicar(double total);
}

// Salida esperada:
//   Normal: 100.0
//   Fidelidad: 90.0
