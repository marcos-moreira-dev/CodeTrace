// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Editor de las notas de una ronda en un juego ficticio.
// Patrón command: Deshacer o rehacer acciones encapsuladas.
// Glosario: Ronda: segmento breve de una partida; deshacer: restaurar la nota anterior.
// Este archivo define exactamente un tipo reutilizable, sin main.
// Compilar: javac --release 21 -encoding UTF-8 -d . AgregarTexto.java Editor.java Comando.java MainCommand.java
// Ejecutar: java codetrace.practica.patrones.command.MainCommand
// Desde la carpeta del ejercicio, en una copia.

package codetrace.practica.patrones.command;

/** Ejemplo de consola: ejecutar codetrace.practica.patrones.command.MainCommand; salida esperada: Hola. */

/** Comando concreto que guarda el estado anterior para deshacer. */
public final class AgregarTexto implements Comando {
    private final Editor receptor;
    private final String texto;
    private int longitudAnterior=-1;
    // Vincula la edición concreta con el receptor y el texto que se añadirá.
    public AgregarTexto(Editor receptor,String texto){
        this.receptor=receptor;this.texto=texto;
    }
    // Guarda la longitud previa para poder revertir la inserción sin copiar todo el texto.
    public void ejecutar(){
        if(longitudAnterior>=0)throw new IllegalStateException("Ya ejecutado");
        longitudAnterior=receptor.longitud();
        receptor.agregar(texto);
    }
    // Restaura la longitud previa; presupone deshacer en orden inverso a la ejecución.
    public void deshacer(){
        if(longitudAnterior<0)throw new IllegalStateException("Sin ejecución");
        receptor.borrarDesde(longitudAnterior);
        longitudAnterior=-1;
    }
}

// Salida esperada:
//   Hola
