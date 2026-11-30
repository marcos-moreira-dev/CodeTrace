// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Este archivo define exactamente un tipo reutilizable, sin main.
// Compilar: javac --release 21 -encoding UTF-8 -d . Escucha.java MainObservadorBasico.java Observador.java
// Ejecutar: java -cp . MainObservadorBasico

/** Ejemplo de consola: ejecutar MainObservadorBasico; salida esperada: consola=42 log=42. */

/** Contrato de notificación del observador básico. */
@FunctionalInterface
public interface Escucha {
    // Notifica al suscriptor el nuevo valor sin imponer su reacción concreta.
    void alCambiar(int nuevoValor);
}

// Salida esperada:
//   consola=42 log=42
