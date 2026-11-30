// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ComandoMarcador.java MainCommandCS.java MarcadorPartida.java SumarRondaCt.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.command.MainCommandCS
// Dominio: Counter-Strike — el marcador permite registrar y deshacer resultados de ronda.
// Patrón: Command. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista; ronda = etapa corta que suma un punto al equipo ganador.
package codetrace.practica.counterstrike.command;

import java.util.Objects;

/** Comando concreto: añade un punto virtual y puede revertir ese cambio. */
public final class SumarRondaCt implements ComandoMarcador {
    private final MarcadorPartida receptor;
    private boolean ejecutado;

    // Vincula la petición reversible con su receptor.
    public SumarRondaCt(MarcadorPartida receptor) {
        this.receptor = Objects.requireNonNull(receptor);
    }

    // Aplica una sola vez el cambio y registra que ahora puede deshacerse.
    @Override public void ejecutar() {
        if (ejecutado) throw new IllegalStateException("Ya ejecutado");
        receptor.sumarCt();
        ejecutado = true;
    }

    // Revierte el incremento y vuelve a habilitar una ejecución futura.
    @Override public void deshacer() {
        if (!ejecutado) throw new IllegalStateException("Sin ejecutar");
        receptor.restarCt();
        ejecutado = false;
    }
}

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
