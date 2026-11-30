// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoBase.java AvisoDeRonda.java AvisoEquipo.java AvisoUrgente.java DecoradorAviso.java MainDecoratorCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.decorator.MainDecoratorCS
// Dominio: Counter-Strike — mensajes del equipo que reciben etiquetas informativas.
// Patrón: Decorator; ejercicio educativo no oficial.
// Glosario: Ronda = etapa breve de partida; rehén = personaje virtual que puede rescatarse.
package codetrace.practica.counterstrike.decorator;

/** Cliente: combina decoradores sin crear variantes para cada combinación. */
public final class MainDecoratorCS {
    // Compone envoltorios de presentación y consulta el resultado a través del contrato común.
    public static void main(String[] args) {
        AvisoEquipo original = new AvisoBase("Rehén virtual rescatado");

        // Primero URGENTE y después RONDA: el segundo envuelve al primero.
        AvisoEquipo decorado = new AvisoDeRonda(new AvisoUrgente(original), 12);

        // Cada llamada texto() delega hasta llegar al aviso base.
        System.out.println(decorado.texto());
    }
}

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
