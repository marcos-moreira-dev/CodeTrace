// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . AvisoBase.java AvisoDeRonda.java AvisoEquipo.java AvisoUrgente.java DecoradorAviso.java MainDecoratorCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.decorator.MainDecoratorCS
// Dominio: Counter-Strike — mensajes del equipo que reciben etiquetas informativas.
// Patrón: Decorator; ejercicio educativo no oficial.
// Glosario: Ronda = etapa breve de partida; rehén = personaje virtual que puede rescatarse.
package codetrace.practica.counterstrike.decorator;

import java.util.Objects;

/** Decorador base: delega al aviso envuelto y evita perder el componente. */
public abstract class DecoradorAviso implements AvisoEquipo {
    protected final AvisoEquipo envuelto;
    // Conserva una referencia válida al componente que cumple el mismo contrato.
    protected DecoradorAviso(AvisoEquipo envuelto) {
        this.envuelto = Objects.requireNonNull(envuelto);
    }
}

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
