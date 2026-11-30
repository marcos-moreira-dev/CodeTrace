// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Marcador de ronda que notifica resultados a los espectadores.
// Patrón observer: Varios observadores reciben cambios sin ser consultados continuamente.
// Glosario: Ronda: segmento breve de una partida; marcador: registro de resultados.
// Compilar: javac --release 21 -encoding UTF-8 -d . Escucha.java MainObservadorBasico.java Observador.java
// Ejecutar: java -cp . MainObservadorBasico
// Sin main: compilación de clase reutilizable.

import java.util.ArrayList;
import java.util.List;

/**
 * Emisor Observer básico basado en una lista de interfaces funcionales.
 *
 * <p>No conoce las acciones ejecutadas por suscriptores, solo publica
 * el nuevo valor. En este ejercicio la lista no está sincronizada y
 * no hay desuscripción: en una aplicación real deben especificarse
 * esas políticas de ciclo de vida y manejo de excepciones.
 */
public final class Observador {
    private final List<Escucha> oyentes = new ArrayList<>();
    private int valor;

    // Registra una reacción interesada en cambios posteriores del valor.
    public void suscribir(Escucha escucha) {
        oyentes.add(escucha);
    }

    // Modifica el estado del emisor y comunica el nuevo valor a todos los oyentes.
    public void actualizar(int nuevoValor) {
        valor = nuevoValor;
        for (Escucha escucha : oyentes) escucha.alCambiar(valor);
    }

    // Expone el estado actual sin producir una nueva notificación.
    public int valor() {
        return valor;
    }
}

// Salida esperada:
//   consola=42 log=42
