// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AdaptadorPing.java MainAdapterCS.java TelemetriaLegada.java VistaPing.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.adapter.MainAdapterCS
// Dominio: Counter-Strike — el servidor de la partida informa la latencia en microsegundos pero el HUD espera milisegundos.
// Patrón: Adapter; ejercicio independiente, no oficial.
// Glosario: Ping = latencia de la conexión; ms = milisegundos; microsegundo = milésima parte de un ms.
package codetrace.practica.counterstrike.adapter;

/** Cliente: solo conoce VistaPing, no necesita saber la unidad legada. */
public final class MainAdapterCS {
    // Ensamble del cliente: conecta el proveedor incompatible con el contrato objetivo.
    public static void main(String[] args) {
        TelemetriaLegada servidor = new TelemetriaLegada();
        VistaPing hud = new AdaptadorPing(servidor);
        // El adaptador permite usar la API antigua sin cambiar el HUD.
        System.out.println(hud.mostrarPing());
    }
}

// Salida esperada:
//   Ping: 42 ms
