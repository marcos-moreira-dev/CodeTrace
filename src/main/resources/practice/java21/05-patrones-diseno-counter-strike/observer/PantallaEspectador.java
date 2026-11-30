// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainObserverCS.java MarcadorRonda.java ObservadorPuntuacion.java PantallaEspectador.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.observer.MainObserverCS
// Dominio: Counter-Strike — la puntuación de las rondas se informa a los espectadores.
// Patrón: Observer. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista del juego; T = equipo terrorista del juego; HUD = indicadores visibles en pantalla.
package codetrace.practica.counterstrike.observer;

/** Observador concreto: representa el HUD de un espectador virtual. */
public final class PantallaEspectador implements ObservadorPuntuacion {
    // Presenta la notificación recibida sin intervenir en el publicador.
    @Override public void actualizar(String equipo, int puntos) {
        System.out.println("HUD: " + equipo + "=" + puntos);
    }
}

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
