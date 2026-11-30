// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Compilar: javac --release 21 -encoding UTF-8 -d . CentroEventos.java Evento.java MainObserver.java Observador.java
// Ejecutar: java -cp . codetrace.observer.MainObserver
package codetrace.observer;
/**
 * Cliente Observer: CentroEventos publica sin conocer los observadores
 * concretos. La lambda implementa una interfaz funcional que recibe
 * Evento; no se requiere una clase por cada suscriptor.
 *
 * Separa notificación del dominio frente a las reacciones del cliente.
 */
public final class MainObserver {
    // Registra una reacción mediante una lambda y publica un evento sin acoplar el emisor al comportamiento del suscriptor.
    public static void main(String[] args) {
        CentroEventos centro = new CentroEventos();
        centro.registrar(evento -> System.out.println(evento.mensaje()));
        centro.publicar(new Evento("Nueva venta"));
    }
}

/*
 * Salida esperada de consola:
 *   Nueva venta
 * La lambda suscrita recibe el Evento y presenta su mensaje.
 */

