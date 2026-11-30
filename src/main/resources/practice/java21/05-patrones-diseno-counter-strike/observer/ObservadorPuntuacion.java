// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . MainObserverCS.java MarcadorRonda.java ObservadorPuntuacion.java PantallaEspectador.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.observer.MainObserverCS
// Dominio: Counter-Strike — la puntuación de las rondas se informa a los espectadores.
// Patrón: Observer. Cada componente tiene su propia responsabilidad.
// Glosario: CT = equipo antiterrorista del juego; T = equipo terrorista del juego; HUD = indicadores visibles en pantalla.
package codetrace.practica.counterstrike.observer;

/** Contrato de quien desea recibir cambios del marcador. */
@FunctionalInterface
public interface ObservadorPuntuacion {
    // Contrato mediante el que cada observador recibe la información publicada.
    void actualizar(String equipo, int puntos);
}

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
