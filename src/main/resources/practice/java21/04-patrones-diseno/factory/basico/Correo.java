// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Universo compartido: Arena Táctica, juego competitivo ficticio por equipos.
// Dominio: Correo de avisos de una competición ficticia por equipos.
// Patrón factory: Crear mensajes mediante un contrato en lugar de acoplar el cliente.
// Glosario: Torneo: competición que agrupa varias partidas.
// Componente didáctico reutilizable: este archivo no tiene main.
// Compilar: javac --release 21 -encoding UTF-8 -d . Correo.java Factory.java MainFactoryBasica.java Mensaje.java
// Ejecutar: java -cp . MainFactoryBasica

/** Implementación concreta de Mensaje mediante un record de Java 21. */
public record Correo(String destino) implements Mensaje {
    // Implementa el comportamiento concreto del producto devuelto por la fábrica; aquí simula el envío.
    @Override public String enviar() {
        return "Correo a " + destino;
    }
}

// Salida esperada:
//   Correo a cliente@example.invalid
