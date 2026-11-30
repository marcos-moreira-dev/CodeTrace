// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Avisos que recibe un equipo durante una ronda ficticia.
// Patrón decorator: Añadir formato o información sin cambiar el notificador original.
// Glosario: Ronda: segmento breve de la partida; equipo: conjunto de jugadores.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainDecorator.java Notificador.java Notificadores.java
// Ejecutar: java -cp . codetrace.practica.decorator.MainDecorator

package codetrace.practica.decorator;

/** Contrato básico para entregar una notificación. */
@FunctionalInterface
public interface Notificador {
    // Operación común que pueden implementar tanto el componente original como los envoltorios.
    void enviar(String mensaje);
}

// Salida esperada:
//   Enviado: [INFO] Servicio disponible
//   Envíos acumulados: 1
//   Enviado: [INFO] Proceso finalizado
//   Envíos acumulados: 2
