// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainObserverCS.java MarcadorRonda.java ObservadorPuntuacion.java PantallaEspectador.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.observer.MainObserverCS
// Dominio: Counter-Strike — la puntuación de las rondas se informa a los espectadores.
// Patrón: Observer. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista del juego; T = equipo terrorista del juego; HUD = indicadores visibles en pantalla.
package codetrace.practica.counterstrike.observer;

/** Cliente: conecta el marcador con el HUD sin actualizaciones manuales. */
public final class MainObserverCS {
    // Registra una reacción y comprueba que los cambios se publican sin intervención manual del cliente.
    public static void main(String[] args) {
        MarcadorRonda marcador = new MarcadorRonda();
        marcador.suscribir(new PantallaEspectador());

        // Simulamos dos cambios del marcador; el observador imprime ambos.
        marcador.anotar("CT", 2);
        marcador.anotar("T", 1);
    }
}

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
