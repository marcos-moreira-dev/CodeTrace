// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GestorEconomia.java MainStrategyCS.java PoliticaCompra.java PoliticaEco.java PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.strategy.MainStrategyCS
// Dominio: Counter-Strike — la economía virtual de rondas admite distintas políticas.
// Patrón: Strategy. Cada componente tiene su propia responsabilidad.
// Glosario: Eco = ronda de ahorro de créditos del juego; créditos = dinero virtual de la partida.
package codetrace.practica.counterstrike.strategy;

/** Estrategia de compra: la regla puede cambiar sin modificar el cliente. */
@FunctionalInterface
public interface PoliticaCompra {
    // Contrato común de las políticas intercambiables.
    String decidir(int creditos);
}

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
