// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Compilar: javac --release 21 -encoding UTF-8 -d . ConfiguracionSala.java ConfiguradorSala.java MainBuilderCS.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.builder.MainBuilderCS
// Dominio: Counter-Strike — el anfitrión configura una sala privada de Counter-Strike por pasos.
// Patrón: Builder; ejercicio independiente, no oficial.
// Glosario: Sala = partida personalizada; mapa = escenario virtual; rehén = personaje virtual que puede ser objetivo de rescate.
package codetrace.practica.counterstrike.builder;

/** Builder: acumula opciones y construye la configuración solo al final. */
public final class ConfiguradorSala {
    private String mapa = "de_dust2";
    private int rondas = 6;
    private boolean rescateRehenes;

    // Selecciona el escenario de la configuración pendiente.
    public ConfiguradorSala mapa(String nuevoMapa) {
        this.mapa = nuevoMapa;
        return this; // Permite encadenar configurador.mapa(...).rondas(...).
    }
    // Establece la duración lógica de la sesión en rondas.
    public ConfiguradorSala rondas(int cantidad) {
        this.rondas = cantidad;
        return this;
    }
    // Configura la modalidad de la partida ficticia.
    public ConfiguradorSala rescateRehenes(boolean habilitar) {
        this.rescateRehenes = habilitar;
        return this;
    }
    // Materializa el producto inmutable con todas las opciones acumuladas.
    public ConfiguracionSala construir() {
        // Aquí se valida la configuración final mediante el constructor del record.
        return new ConfiguracionSala(mapa, rondas, rescateRehenes);
    }
}

// Salida esperada:
//   Sala: cs_office, rondas=12, rehenes=true
