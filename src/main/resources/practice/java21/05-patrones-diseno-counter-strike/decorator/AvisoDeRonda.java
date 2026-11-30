// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoBase.java AvisoDeRonda.java AvisoEquipo.java AvisoUrgente.java DecoradorAviso.java MainDecoratorCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.decorator.MainDecoratorCS
// Dominio: Counter-Strike — mensajes del equipo que reciben etiquetas informativas.
// Patrón: Decorator; ejercicio educativo no oficial.
// Glosario: Ronda = etapa breve de partida; rehén = personaje virtual que puede rescatarse.
package codetrace.practica.counterstrike.decorator;

/** Otro decorador compatible: antepone el número de ronda. */
public final class AvisoDeRonda extends DecoradorAviso {
    private final int ronda;
    // Configura el envoltorio con el dato adicional de presentación.
    public AvisoDeRonda(AvisoEquipo aviso, int ronda) {
        super(aviso);
        this.ronda = ronda;
    }
    // Agrega su prefijo al resultado delegado sin cambiar el componente interno.
    @Override public String texto() {
        return "[RONDA " + ronda + "] " + envuelto.texto();
    }
}

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
