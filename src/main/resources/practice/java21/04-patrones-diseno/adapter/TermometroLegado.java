// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Termómetro antiguo del servidor que aloja partidas.
// Patrón adapter: Convertir una lectura antigua a la interfaz esperada.
// Glosario: Servidor de partida: computadora que coordina el juego.
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorTemperatura.java MainAdapter.java SensorCelsius.java TermometroLegado.java
// Ejecutar: java -cp . codetrace.practica.adapter.MainAdapter

package codetrace.practica.adapter;

/**
 * API heredada hipotética: su unidad es Fahrenheit, no Celsius.
 * Simula un proveedor cuyo contrato no se puede cambiar.
 */
public final class TermometroLegado {
    private final double fahrenheit;

    // Inicializa la lectura en la unidad de la API existente.
    public TermometroLegado(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    // Expone la lectura original sin conocer el contrato objetivo.
    public double lecturaFahrenheit() { return fahrenheit; }
}

// Salida esperada:
//   Temperatura: 25.0 °C
