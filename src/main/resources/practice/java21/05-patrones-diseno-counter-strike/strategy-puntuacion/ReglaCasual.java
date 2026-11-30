// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainPuntuacionCS.java ReglaCasual.java ReglaCompetitiva.java ReglaPuntos.java TablaPuntos.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.puntuacion.MainPuntuacionCS
// Dominio: Counter-Strike — comparar puntuaciones de torneos casuales y competitivos.
// Patrón: Strategy (variante de tarifas); ejemplo didáctico independiente.
// Glosario: Casual = modo más relajado; competitivo = encuentro con reglas de clasificación; victoria = ronda ganada.
package codetrace.practica.counterstrike.puntuacion;

/** En este torneo ficticio cada victoria casual vale 2 puntos. */
public final class ReglaCasual implements ReglaPuntos {
    // Aplica el criterio de dos puntos por victoria definido para este modelo ficticio.
    @Override public int calcular(int victorias) { return victorias * 2; }
}

// Salida esperada:
//   Casual: 4 puntos
//   Competitivo: 6 puntos
