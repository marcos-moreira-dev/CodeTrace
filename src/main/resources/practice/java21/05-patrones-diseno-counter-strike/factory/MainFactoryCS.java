// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . FabricaMensaje.java MainFactoryCS.java MensajeChat.java MensajeSala.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.factory.MainFactoryCS
// Dominio: Counter-Strike — chat de equipo: generar un aviso sin construir su implementación en el cliente.
// Patrón: Simple Factory; ejercicio educativo no oficial.
// Glosario: Chat = canal de mensajes de la partida; ronda = etapa breve del encuentro.
package codetrace.practica.counterstrike.factory;

/** Cliente: utiliza el contrato, no los detalles de construcción del chat. */
public final class MainFactoryCS {
    // Obtiene el aviso mediante la fábrica y consume el contrato del producto.
    public static void main(String[] args) {
        MensajeSala aviso = FabricaMensaje.crearAvisoDeRonda("Ronda iniciada");
        // En otro cliente podría cambiarse el producto sin cambiar mostrar().
        System.out.println(aviso.mostrar());
    }
}

// Salida esperada:
//   Chat de equipo: Ronda iniciada
