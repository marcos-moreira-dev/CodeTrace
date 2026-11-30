// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Compilar: javac --release 21 -encoding UTF-8 -d . CentroEventos.java Evento.java MainObserver.java Observador.java
// Ejecutar: java -cp . codetrace.observer.MainObserver
package codetrace.observer;
// Contrato del receptor que permite al publicador notificar implementaciones diferentes.
public interface Observador {
    // Recibe el evento publicado para realizar la reacción propia del suscriptor.
    void actualizar(Evento evento);
}

// Salida esperada:
//   Nueva venta
