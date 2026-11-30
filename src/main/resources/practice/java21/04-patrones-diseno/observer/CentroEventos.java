// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Compilar: javac --release 21 -encoding UTF-8 -d . CentroEventos.java Evento.java MainObserver.java Observador.java
// Ejecutar: java -cp . codetrace.observer.MainObserver
package codetrace.observer;
import java.util.ArrayList;
import java.util.List;
// Sujeto publicador: conserva los suscriptores y distribuye eventos mediante su contrato común.
public final class CentroEventos {
    private final List<Observador> observadores = new ArrayList<>();
    // Agrega un observador a la colección de receptores de futuros eventos.
    public void registrar(Observador observador) {
        observadores.add(observador);
    }
    // Notifica sincrónicamente a los observadores registrados sin conocer sus reacciones concretas.
    public void publicar(Evento evento) {
        for (Observador observador : observadores)
            observador.actualizar(evento);
    }
}

// Salida esperada:
//   Nueva venta
