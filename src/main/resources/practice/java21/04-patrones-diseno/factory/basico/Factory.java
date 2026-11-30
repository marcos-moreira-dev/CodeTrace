// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Correo de avisos de una competición ficticia por equipos.
// Patrón factory: Crear mensajes mediante un contrato en lugar de acoplar el cliente.
// Glosario: Torneo: competición que agrupa varias partidas.
// Compilar: javac --release 21 -encoding UTF-8 -d . Correo.java Factory.java MainFactoryBasica.java Mensaje.java
// Ejecutar: java -cp . MainFactoryBasica
// Sin main: es una clase o interfaz para compilar y reutilizar.

/**
 * Fábrica simple de mensajes, no patrón Factory Method por herencia.
 *
 * <p>Su única responsabilidad es concentrar el conocimiento de la clase
 * concreta Correo y devolverla mediante el contrato Mensaje.
 * Ambos se definen en sus propios archivos para visualizar la arquitectura. El cliente
 * depende del contrato, no de la decisión de creación. La versión GoF
 * con creadores polimórficos está en factory-method/.
 */
public final class Factory {
    // Centraliza la construcción del producto concreto y devuelve únicamente su contrato.
    public static Mensaje crear(String destino) {
        return new Correo(destino);
    }
}

// Salida esperada:
//   Correo a cliente@example.invalid
