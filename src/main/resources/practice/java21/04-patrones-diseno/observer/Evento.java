// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Compilar: javac --release 21 -encoding UTF-8 -d . CentroEventos.java Evento.java MainObserver.java Observador.java
// Ejecutar: java -cp . codetrace.observer.MainObserver
package codetrace.observer;
// Transporta el mensaje inmutable que comparten el publicador y sus observadores.
public record Evento(String mensaje) { }

// Salida esperada:
//   Nueva venta
