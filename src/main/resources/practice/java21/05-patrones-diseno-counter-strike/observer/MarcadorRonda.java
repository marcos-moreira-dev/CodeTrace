// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainObserverCS.java MarcadorRonda.java ObservadorPuntuacion.java PantallaEspectador.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.observer.MainObserverCS
// Dominio: Counter-Strike — la puntuación de las rondas se informa a los espectadores.
// Patrón: Observer. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista del juego; T = equipo terrorista del juego; HUD = indicadores visibles en pantalla.
package codetrace.practica.counterstrike.observer;

import java.util.ArrayList;
import java.util.List;

/** Sujeto observable: conoce a sus suscriptores, no sus pantallas concretas. */
public final class MarcadorRonda {
    private final List<ObservadorPuntuacion> observadores = new ArrayList<>();

    // Incorpora un receptor al conjunto de interesados en futuras notificaciones.
    public void suscribir(ObservadorPuntuacion observador) {
        // Guardamos cada suscripción para futuras actualizaciones de ronda.
        observadores.add(observador);
    }

    // Publica los datos de una actualización a todos los suscriptores de forma síncrona.
    public void anotar(String equipo, int puntos) {
        // Este ciclo notifica a TODOS, a diferencia de Chain of Responsibility.
        for (ObservadorPuntuacion observador : observadores)
            observador.actualizar(equipo, puntos);
    }
}

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
