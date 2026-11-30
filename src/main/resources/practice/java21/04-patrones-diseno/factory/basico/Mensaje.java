// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Comunicaciones del torneo: crear avisos para participantes.
// Patrón factory: Una fábrica devuelve un mensaje sin exponer el tipo concreto.
// Glosario: Torneo: competición entre varios equipos y partidas.
// Componente didáctico reutilizable: este archivo no tiene main.
// Compilar: javac --release 21 -encoding UTF-8 -d . Correo.java Factory.java MainFactoryBasica.java Mensaje.java
// Ejecutar: java -cp . MainFactoryBasica

/** Contrato independiente: la fábrica devuelve esta abstracción. */
public interface Mensaje {
    // Define la operación común del producto que recibe el cliente.
    String enviar();
}

// Salida esperada:
//   Correo a cliente@example.invalid
