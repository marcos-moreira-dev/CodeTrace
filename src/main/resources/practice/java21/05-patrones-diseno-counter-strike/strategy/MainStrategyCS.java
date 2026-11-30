// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GestorEconomia.java MainStrategyCS.java PoliticaCompra.java PoliticaEco.java PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.strategy.MainStrategyCS
// Dominio: Counter-Strike — la economía virtual de rondas admite distintas políticas.
// Patrón: Strategy. Cada componente tiene su propia responsabilidad.
// Glosario: Eco = ronda de ahorro de créditos del juego; créditos = dinero virtual de la partida.
package codetrace.practica.counterstrike.strategy;

/** Cliente: elige una estrategia y la cambia durante la demostración. */
public final class MainStrategyCS {
    // Compara dos reglas sobre el mismo presupuesto virtual.
    public static void main(String[] args) {
        GestorEconomia economia = new GestorEconomia(new PoliticaEco());
        // Misma cantidad de créditos, resultado diferente según la estrategia.
        System.out.println(economia.plan(1500));
        economia.cambiarPolitica(new PoliticaEquipo());
        System.out.println(economia.plan(1500));
    }
}

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
