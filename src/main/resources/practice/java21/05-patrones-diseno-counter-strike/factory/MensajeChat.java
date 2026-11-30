// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . FabricaMensaje.java MainFactoryCS.java MensajeChat.java MensajeSala.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factory.MainFactoryCS
// Dominio: Counter-Strike — chat de equipo: generar un aviso sin construir su implementación en el cliente.
// Patrón: Simple Factory; ejercicio educativo no oficial.
// Glosario: Chat = canal de mensajes de la partida; ronda = etapa breve del encuentro.
package codetrace.practica.counterstrike.factory;

/** Producto concreto: un mensaje de texto mostrado dentro del juego. */
public record MensajeChat(String contenido) implements MensajeSala {
    // Implementa la representación concreta de un mensaje de chat simulado.
    @Override public String mostrar() {
        return "Chat de equipo: " + contenido;
    }
}

// Salida esperada:
//   Chat de equipo: Ronda iniciada
