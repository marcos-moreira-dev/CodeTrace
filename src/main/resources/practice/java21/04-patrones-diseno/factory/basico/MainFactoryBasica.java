// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Comunicaciones del torneo: crear avisos para participantes.
// Patrón factory: Una fábrica devuelve un mensaje sin exponer el tipo concreto.
// Glosario: Torneo: competición entre varios equipos y partidas.
// Compilar: javac --release 21 -encoding UTF-8 -d . Correo.java Factory.java MainFactoryBasica.java Mensaje.java
// Ejecutar: java -cp . MainFactoryBasica

/**
 * Cliente de una fábrica simple, distinto de Factory Method GoF.
 *
 * <p>Una fábrica simple concentra la creación de un objeto para que
 * otros consumidores conozcan el contrato Mensaje, pero no construyan
 * la implementación concreta Correo. No es obligatorio llamarla
 * Factory Method: en ese patrón la creación se delega habitualmente
 * a subclases de una abstracción creadora.
 *
 * <p>Mensaje.java enseña el contrato; Correo.java, el record; Factory.java, la creación.
 * Aquí solo invocamos y presentamos el resultado, manteniendo el
 * foco en la responsabilidad de cada archivo. La relación queda
 * visible también en el mapa de dependencias de CodeTrace.
 */
public final class MainFactoryBasica {
    // Obtiene un producto mediante la fábrica simple y lo utiliza sin instanciar directamente su clase concreta.
    public static void main(String[] args) {
        Mensaje mensaje = Factory.crear("cliente@example.invalid");
        System.out.println(mensaje.enviar());
    }
}

/*
 * Salida esperada de consola:
 *   Correo a cliente@example.invalid
 * El cliente recibe el contrato Mensaje sin construir Correo directamente.
 */

