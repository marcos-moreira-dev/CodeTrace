// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ComandoMarcador.java MainCommandCS.java MarcadorPartida.java SumarRondaCt.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.command.MainCommandCS
// Dominio: Counter-Strike — el marcador permite registrar y deshacer resultados de ronda.
// Patrón: Command. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista; ronda = etapa corta que suma un punto al equipo ganador.
package codetrace.practica.counterstrike.command;

/** Cliente: invoca comandos; el marcador no conoce el historial. */
public final class MainCommandCS {
    // Comprueba que el mismo comando puede aplicar y revertir un cambio de estado.
    public static void main(String[] args) {
        MarcadorPartida marcador = new MarcadorPartida();
        ComandoMarcador comando = new SumarRondaCt(marcador);

        // Ejecutar modifica el receptor a través de la interfaz del comando.
        comando.ejecutar();
        System.out.println("Tras ejecutar: CT=" + marcador.rondasCt());

        // Deshacer usa el mismo objeto comando para revertir ese cambio.
        comando.deshacer();
        System.out.println("Tras deshacer: CT=" + marcador.rondasCt());
    }
}

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
