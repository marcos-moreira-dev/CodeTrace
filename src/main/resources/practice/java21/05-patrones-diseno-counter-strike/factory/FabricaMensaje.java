// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . FabricaMensaje.java MainFactoryCS.java MensajeChat.java MensajeSala.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factory.MainFactoryCS
// Dominio: Counter-Strike — chat de equipo: generar un aviso sin construir su implementación en el cliente.
// Patrón: Simple Factory; ejercicio educativo no oficial.
// Glosario: Chat = canal de mensajes de la partida; ronda = etapa breve del encuentro.
package codetrace.practica.counterstrike.factory;

/** Fábrica simple: decide qué objeto concreto se devuelve. */
public final class FabricaMensaje {
    private FabricaMensaje() {}
    // Centraliza la creación del producto concreto y devuelve su abstracción.
    public static MensajeSala crearAvisoDeRonda(String texto) {
        // El cliente recibe MensajeSala; no necesita crear MensajeChat.
        return new MensajeChat(texto);
    }
}

// Salida esperada:
//   Chat de equipo: Ronda iniciada
