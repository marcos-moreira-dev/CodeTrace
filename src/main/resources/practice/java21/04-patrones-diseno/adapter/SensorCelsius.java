// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Termómetro antiguo del servidor que aloja partidas.
// Patrón adapter: Convertir una lectura antigua a la interfaz esperada.
// Glosario: Servidor de partida: computadora que coordina el juego.
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorTemperatura.java MainAdapter.java SensorCelsius.java TermometroLegado.java
// Ejecutar: java -cp . codetrace.practica.adapter.MainAdapter

package codetrace.practica.adapter;

/** Contrato que espera el código cliente, independiente del proveedor. */
public interface SensorCelsius {
    // Define la unidad que esperan los consumidores del dominio.
    double leerCelsius();
}

// Salida esperada:
//   Temperatura: 25.0 °C
