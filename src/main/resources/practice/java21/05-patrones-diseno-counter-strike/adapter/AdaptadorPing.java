// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorPing.java MainAdapterCS.java TelemetriaLegada.java VistaPing.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.adapter.MainAdapterCS
// Dominio: Counter-Strike — el servidor de la partida informa la latencia en microsegundos pero el HUD espera milisegundos.
// Patrón: Adapter; ejercicio independiente, no oficial.
// Glosario: Ping = latencia de la conexión; ms = milisegundos; microsegundo = milésima parte de un ms.
package codetrace.practica.counterstrike.adapter;

import java.util.Objects;

/** Adaptador: traduce unidades sin alterar la clase que ya existe. */
public final class AdaptadorPing implements VistaPing {
    private final TelemetriaLegada antigua;
    // Vincula el adaptador al proveedor legado mediante composición.
    public AdaptadorPing(TelemetriaLegada antigua) {
        this.antigua = Objects.requireNonNull(antigua);
    }
    // Cumple el contrato del HUD convirtiendo la unidad del proveedor.
    @Override public String mostrarPing() {
        // El HUD usa milisegundos: 42_000 microsegundos / 1_000 = 42 ms.
        int pingMs = antigua.obtenerPingMicrosegundos() / 1_000;
        return "Ping: " + pingMs + " ms";
    }
}

// Salida esperada:
//   Ping: 42 ms
