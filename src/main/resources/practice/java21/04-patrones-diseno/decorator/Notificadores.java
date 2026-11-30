// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Avisos que recibe un equipo durante una ronda ficticia.
// Patrón decorator: Añadir formato o información sin cambiar el notificador original.
// Glosario: Ronda: segmento breve de la partida; equipo: conjunto de jugadores.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainDecorator.java Notificador.java Notificadores.java
// Ejecutar: java -cp . codetrace.practica.decorator.MainDecorator

package codetrace.practica.decorator;

import java.util.Objects;

/**
 * Decoradores que envuelven un contrato sin cambiarlo.
 * Cada capa delega y agrega comportamiento antes o después del envío.
 */
public final class Notificadores {
    private Notificadores() {}

    // Crea el componente concreto que realiza el envío base.
    public static Notificador consola() {
        return mensaje -> System.out.println("Enviado: " + mensaje);
    }

    // Envuelve al componente para transformar el mensaje antes de delegar.
    public static Notificador prefijar(Notificador interno, String prefijo) {
        Objects.requireNonNull(interno);
        Objects.requireNonNull(prefijo);
        return mensaje -> interno.enviar(prefijo + mensaje);
    }

    // Envuelve al componente para añadir un contador de envíos exitosos.
    public static Notificador contar(Notificador interno) {
        Objects.requireNonNull(interno);
        return new Notificador() {
            private int enviados;
            // Delega primero y actualiza el contador solo si el envío retorna normalmente.
            @Override public void enviar(String mensaje) {
                interno.enviar(mensaje);
                System.out.println("Envíos acumulados: " + (++enviados));
            }
        };
    }
}

// Salida esperada:
//   Enviado: [INFO] Servicio disponible
//   Envíos acumulados: 1
//   Enviado: [INFO] Proceso finalizado
//   Envíos acumulados: 2
