// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoBase.java AvisoDeRonda.java AvisoEquipo.java AvisoUrgente.java DecoradorAviso.java MainDecoratorCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.decorator.MainDecoratorCS
// Dominio: Counter-Strike — mensajes del equipo que reciben etiquetas informativas.
// Patrón: Decorator; ejercicio educativo no oficial.
// Glosario: Ronda = etapa breve de partida; rehén = personaje virtual que puede rescatarse.
package codetrace.practica.counterstrike.decorator;

/** Mensaje original, antes de añadirle etiquetas. */
public record AvisoBase(String contenido) implements AvisoEquipo {
    // Devuelve el contenido original que utilizarán las capas decoradoras.
    @Override public String texto() { return contenido; }
}

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
