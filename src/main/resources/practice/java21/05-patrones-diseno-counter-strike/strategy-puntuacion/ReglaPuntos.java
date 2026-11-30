// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainPuntuacionCS.java ReglaCasual.java ReglaCompetitiva.java ReglaPuntos.java TablaPuntos.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.puntuacion.MainPuntuacionCS
// Dominio: Counter-Strike — comparar puntuaciones de torneos casuales y competitivos.
// Patrón: Strategy (variante de tarifas); ejemplo didáctico independiente.
// Glosario: Casual = modo más relajado; competitivo = encuentro con reglas de clasificación; victoria = ronda ganada.
package codetrace.practica.counterstrike.puntuacion;

/** Contrato de algoritmo: el mismo número de victorias da distintos puntos. */
@FunctionalInterface
public interface ReglaPuntos {
    // Define el algoritmo intercambiable que consume el contexto.
    int calcular(int victorias);
}

// Salida esperada:
//   Casual: 4 puntos
//   Competitivo: 6 puntos
