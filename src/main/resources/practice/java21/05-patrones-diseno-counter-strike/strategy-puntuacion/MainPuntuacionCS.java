// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainPuntuacionCS.java ReglaCasual.java ReglaCompetitiva.java ReglaPuntos.java TablaPuntos.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.puntuacion.MainPuntuacionCS
// Dominio: Counter-Strike — comparar puntuaciones de torneos casuales y competitivos.
// Patrón: Strategy (variante de tarifas); ejemplo didáctico independiente.
// Glosario: Casual = modo más relajado; competitivo = encuentro con reglas de clasificación; victoria = ronda ganada.
package codetrace.practica.counterstrike.puntuacion;

/** Cliente: intercambia reglas conservando la misma cantidad de victorias. */
public final class MainPuntuacionCS {
    // Contrasta dos políticas de puntuación sobre los mismos datos de entrada.
    public static void main(String[] args) {
        TablaPuntos tabla = new TablaPuntos(new ReglaCasual());
        int victorias = 2; // Valor ficticio, no resultado real de Counter-Strike.

        System.out.println("Casual: " + tabla.puntos(victorias) + " puntos");
        tabla.cambiarRegla(new ReglaCompetitiva());
        System.out.println("Competitivo: " + tabla.puntos(victorias) + " puntos");
    }
}

// Salida esperada:
//   Casual: 4 puntos
//   Competitivo: 6 puntos
