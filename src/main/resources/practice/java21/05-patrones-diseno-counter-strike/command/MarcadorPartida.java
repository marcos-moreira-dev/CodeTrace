// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ComandoMarcador.java MainCommandCS.java MarcadorPartida.java SumarRondaCt.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.command.MainCommandCS
// Dominio: Counter-Strike — el marcador permite registrar y deshacer resultados de ronda.
// Patrón: Command. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista; ronda = etapa corta que suma un punto al equipo ganador.
package codetrace.practica.counterstrike.command;

/** Receptor: posee el estado verdadero del marcador de la partida. */
public final class MarcadorPartida {
    private int rondasCt;

    // Incrementa la puntuación del receptor sin conocer el objeto que solicitó el cambio.
    public void sumarCt() { rondasCt++; }

    // Revierte un incremento válido preservando un marcador no negativo.
    public void restarCt() {
        // Evitamos que un comando borre un punto que nunca se registró.
        if (rondasCt == 0) throw new IllegalStateException("Marcador vacío");
        rondasCt--;
    }

    // Expone el estado actual para verificar la acción.
    public int rondasCt() { return rondasCt; }
}

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
