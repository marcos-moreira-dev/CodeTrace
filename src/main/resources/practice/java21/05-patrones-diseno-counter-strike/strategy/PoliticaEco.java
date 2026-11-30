// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GestorEconomia.java MainStrategyCS.java PoliticaCompra.java PoliticaEco.java PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.strategy.MainStrategyCS
// Dominio: Counter-Strike — la economía virtual de rondas admite distintas políticas.
// Patrón: Strategy. Cada componente tiene su propia responsabilidad.
// Glosario: Eco = ronda de ahorro de créditos del juego; créditos = dinero virtual de la partida.
package codetrace.practica.counterstrike.strategy;

/** Mantener créditos virtuales para una ronda posterior. */
public final class PoliticaEco implements PoliticaCompra {
    // Devuelve la representación de la política de ahorro del ejemplo.
    @Override public String decidir(int creditos) {
        return "Eco: guardar " + creditos + " créditos";
    }
}

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
