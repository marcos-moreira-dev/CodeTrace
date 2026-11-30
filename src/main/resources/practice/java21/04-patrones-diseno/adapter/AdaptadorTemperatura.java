// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Termómetro antiguo del servidor que aloja partidas.
// Patrón adapter: Convertir una lectura antigua a la interfaz esperada.
// Glosario: Servidor de partida: computadora que coordina el juego.
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorTemperatura.java MainAdapter.java SensorCelsius.java TermometroLegado.java
// Ejecutar: java -cp . codetrace.practica.adapter.MainAdapter

package codetrace.practica.adapter;

import java.util.Objects;

/**
 * Adaptador de una interfaz externa a una interfaz del dominio.
 * No modifica la API del proveedor; convierte unidades antes de exponerlas.
 */
public final class AdaptadorTemperatura implements SensorCelsius {
    private final TermometroLegado proveedor;

    // Recibe por composición el proveedor que tiene un contrato incompatible.
    public AdaptadorTemperatura(TermometroLegado proveedor) {
        this.proveedor = Objects.requireNonNull(proveedor);
    }

    // Traduce la lectura heredada a Celsius para cumplir el contrato objetivo.
    @Override
    public double leerCelsius() {
        return (proveedor.lecturaFahrenheit() - 32.0) * (5.0 / 9.0);
    }
}

// Salida esperada:
//   Temperatura: 25.0 °C
