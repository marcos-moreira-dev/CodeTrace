// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainPuntuacionCS.java ReglaCasual.java ReglaCompetitiva.java ReglaPuntos.java TablaPuntos.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.puntuacion.MainPuntuacionCS
// Dominio: Counter-Strike — comparar puntuaciones de torneos casuales y competitivos.
// Patrón: Strategy (variante de tarifas); ejemplo didáctico independiente.
// Glosario: Casual = modo más relajado; competitivo = encuentro con reglas de clasificación; victoria = ronda ganada.
package codetrace.practica.counterstrike.puntuacion;

import java.util.Objects;

/** Contexto independiente de las reglas concretas de puntuación. */
public final class TablaPuntos {
    private ReglaPuntos regla;
    // Inicializa el contexto con una estrategia válida.
    public TablaPuntos(ReglaPuntos inicial) { cambiarRegla(inicial); }
    // Sustituye la política de cálculo sin cambiar los consumidores del contexto.
    public void cambiarRegla(ReglaPuntos nueva) {
        regla = Objects.requireNonNull(nueva);
    }
    // Valida la entrada y delega el cálculo a la regla seleccionada.
    public int puntos(int victorias) {
        if (victorias < 0) throw new IllegalArgumentException("Victorias negativas");
        // La clase no pregunta si la regla es casual o competitiva.
        return regla.calcular(victorias);
    }
}

// Salida esperada:
//   Casual: 4 puntos
//   Competitivo: 6 puntos
