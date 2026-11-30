// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . GestorEconomia.java MainStrategyCS.java PoliticaCompra.java PoliticaEco.java PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.strategy.MainStrategyCS
// Dominio: Counter-Strike — la economía virtual de rondas admite distintas políticas.
// Patrón: Strategy. Cada componente tiene su propia responsabilidad.
// Glosario: Eco = ronda de ahorro de créditos del juego; créditos = dinero virtual de la partida.
package codetrace.practica.counterstrike.strategy;

import java.util.Objects;

/** Contexto: ejecuta la estrategia sin saber cómo se calcula su respuesta. */
public final class GestorEconomia {
    private PoliticaCompra politica;

    // Inicializa el contexto con la política elegida.
    public GestorEconomia(PoliticaCompra inicial) {
        cambiarPolitica(inicial);
    }

    // Sustituye la regla sin modificar la interfaz del contexto.
    public void cambiarPolitica(PoliticaCompra nueva) {
        politica = Objects.requireNonNull(nueva);
    }

    // Valida el dato de entrada y delega la decisión simulada a la estrategia.
    public String plan(int creditos) {
        if (creditos < 0) throw new IllegalArgumentException("Créditos negativos");
        return politica.decidir(creditos);
    }
}

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
