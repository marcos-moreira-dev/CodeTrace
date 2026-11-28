// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Editor de las notas de una ronda en un juego ficticio.
// Patrón command: Deshacer o rehacer acciones encapsuladas.
// Glosario: Ronda: segmento breve de una partida; deshacer: restaurar la nota anterior.
// Compilar: javac --release 21 -encoding UTF-8 -d . AgregarTexto.java Editor.java Comando.java MainCommand.java
// Ejecutar: java codetrace.practica.patrones.command.MainCommand
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.patrones.command;

import java.util.ArrayDeque;

/**
 * Cliente Command con ejecución y deshacer (Undo).
 *
 * <p>Un Comando encapsula una petición; Editor es el receptor que
 * realmente cambia el texto. El historial almacena comandos ya
 * ejecutados. Esta separación permite registrar, deshacer o enviar
 * peticiones sin acoplar controles de interfaz al dominio.
 *
 * <p>El ejemplo asume deshacer en orden LIFO; ejecutar el mismo
 * comando simultáneamente no está permitido. Sin hilos ni archivos.
 */
public final class MainCommand {
    // Demuestra cómo el cliente despacha comandos sin conocer los detalles de la edición.
    public static void main(String[] args) {
        var editor=new Editor();
        // La pila conserva las acciones ejecutadas para deshacer primero la más reciente.
        var historial=new ArrayDeque<Comando>();
        for(String texto:new String[]{"Hola"," mundo"}) {
            Comando c=new AgregarTexto(editor,texto);
            c.ejecutar();historial.push(c);
        }
        if(!editor.texto().equals("Hola mundo"))throw new AssertionError();
        // Deshacer en orden LIFO evita invalidar los puntos de restauración anteriores.
        historial.pop().deshacer();
        if(!editor.texto().equals("Hola"))throw new AssertionError("Undo");
        System.out.println(editor.texto());
    }
}

/*
 * Salida esperada de consola:
 *   Hola
 * Después de ejecutar «Hola» y « mundo», deshacer el último comando
 * restaura el texto «Hola». Ninguna excepción debe propagarse.
 */
