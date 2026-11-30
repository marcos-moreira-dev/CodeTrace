// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorPing.java MainAdapterCS.java TelemetriaLegada.java VistaPing.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.adapter.MainAdapterCS
// Dominio: Counter-Strike — el servidor de la partida informa la latencia en microsegundos pero el HUD espera milisegundos.
// Patrón: Adapter; ejercicio independiente, no oficial.
// Glosario: Ping = latencia de la conexión; ms = milisegundos; microsegundo = milésima parte de un ms.
package codetrace.practica.counterstrike.adapter;

/** API antigua: entrega la latencia en microsegundos, no milisegundos. */
public final class TelemetriaLegada {
    // Expone una medición fija simulada en la unidad original de la API.
    public int obtenerPingMicrosegundos() { return 42_000; }
}

// Salida esperada:
//   Ping: 42 ms
