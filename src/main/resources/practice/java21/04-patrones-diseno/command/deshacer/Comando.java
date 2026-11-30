// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Editor de las notas de una ronda en un juego ficticio.
// Patrón command: Deshacer o rehacer acciones encapsuladas.
// Glosario: Ronda: segmento breve de una partida; deshacer: restaurar la nota anterior.
// Compilar: javac --release 21 -encoding UTF-8 -d . AgregarTexto.java Editor.java Comando.java MainCommand.java
// Ejecutar: java codetrace.practica.patrones.command.MainCommand
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.patrones.command;

/**
 * Command es un objeto que puede ejecutarse y deshacerse.
 * Se preserva el estado anterior para implementar undo determinista.
 */
public interface Comando {
    // Aplica la petición encapsulada al receptor correspondiente.
    void ejecutar();
    // Revierte una ejecución previa cuando el comando conserva la información necesaria.
    void deshacer();
}

// Salida esperada:
//   Hola
