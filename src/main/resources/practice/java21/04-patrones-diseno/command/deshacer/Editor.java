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
 * Receptor del patrón Command: contiene el estado del texto.
 * El comando no posee la UI, sino que encapsula una petición.
 */
public final class Editor {
    private final StringBuilder contenido=new StringBuilder();
    // Expone el punto de restauración que el comando necesita antes de editar.
    public int longitud(){return contenido.length();}
    // Realiza la modificación solicitada por el comando concreto.
    public void agregar(String texto){contenido.append(texto);}
    // Elimina el sufijo añadido para restablecer la nota anterior.
    public void borrarDesde(int inicio){contenido.setLength(inicio);}
    // Entrega el estado actual para mostrarlo o comprobar el resultado de la edición.
    public String texto(){return contenido.toString();}
}

// Salida esperada:
//   Hola
