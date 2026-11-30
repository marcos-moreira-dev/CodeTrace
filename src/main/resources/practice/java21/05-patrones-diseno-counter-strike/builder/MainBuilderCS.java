// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ConfiguracionSala.java ConfiguradorSala.java MainBuilderCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.builder.MainBuilderCS
// Dominio: Counter-Strike — el anfitrión configura una sala privada de Counter-Strike por pasos.
// Patrón: Builder; ejercicio independiente, no oficial.
// Glosario: Sala = partida personalizada; mapa = escenario virtual; rehén = personaje virtual que puede ser objetivo de rescate.
package codetrace.practica.counterstrike.builder;

/** Cliente: crea una configuración legible sin un constructor de muchos datos. */
public final class MainBuilderCS {
    // Configura el producto por pasos y consulta los valores de la configuración terminada.
    public static void main(String[] args) {
        // cs_office es un nombre de mapa del juego; no se carga ningún recurso real.
        ConfiguracionSala sala = new ConfiguradorSala()
                .mapa("cs_office")
                .rondas(12)
                .rescateRehenes(true)
                .construir();

        // Un record ofrece accesores con el nombre exacto de cada componente.
        System.out.println("Sala: " + sala.mapa() + ", rondas=" + sala.rondas()
                + ", rehenes=" + sala.rescateRehenes());
    }
}

// Salida esperada:
//   Sala: cs_office, rondas=12, rehenes=true
