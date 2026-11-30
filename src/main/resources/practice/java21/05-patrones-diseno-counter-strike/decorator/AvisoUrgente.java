// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoBase.java AvisoDeRonda.java AvisoEquipo.java AvisoUrgente.java DecoradorAviso.java MainDecoratorCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.decorator.MainDecoratorCS
// Dominio: Counter-Strike — mensajes del equipo que reciben etiquetas informativas.
// Patrón: Decorator; ejercicio educativo no oficial.
// Glosario: Ronda = etapa breve de partida; rehén = personaje virtual que puede rescatarse.
package codetrace.practica.counterstrike.decorator;

/** Agrega la etiqueta URGENTE sin modificar AvisoBase. */
public final class AvisoUrgente extends DecoradorAviso {
    // Recibe el componente que se desea decorar.
    public AvisoUrgente(AvisoEquipo aviso) { super(aviso); }
    // Añade una etiqueta al texto obtenido del componente envuelto.
    @Override public String texto() {
        return "[URGENTE] " + envuelto.texto();
    }
}

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
