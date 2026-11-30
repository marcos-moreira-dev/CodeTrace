// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ComandoMarcador.java MainCommandCS.java MarcadorPartida.java SumarRondaCt.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.command.MainCommandCS
// Dominio: Counter-Strike — el marcador permite registrar y deshacer resultados de ronda.
// Patrón: Command. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista; ronda = etapa corta que suma un punto al equipo ganador.
package codetrace.practica.counterstrike.command;

/** Acción reversible: qué ejecutar y cómo deshacerla. */
public interface ComandoMarcador {
    // Aplica la acción encapsulada al receptor.
    void ejecutar();
    // Revierte la acción previamente ejecutada.
    void deshacer();
}

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
