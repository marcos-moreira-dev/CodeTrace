// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

import java.util.List;
import java.util.Objects;

/**
 * Agrupa personajes de uno de los bandos de Counter-Strike.
 * List.copyOf conserva una alineación (roster) estable durante la partida;
 * los Jugador que contiene sí pueden cambiar créditos y estadísticas.
 */
public final class Equipo {
    private final Bando bando;
    private final List<Jugador> jugadores;

    // Valida la composición del equipo y conserva una alineación estable de jugadores.
    public Equipo(Bando bando, List<Jugador> jugadores) {
        this.bando = Objects.requireNonNull(bando, "bando");
        // El equipo mantiene las referencias a los personajes registrados:
        // si Astra compra un objeto, el roster sigue apuntando al mismo Astra.
        this.jugadores = List.copyOf(jugadores);
        // Verificamos que ningún personaje T haya entrado por error al
        // roster CT, o viceversa: sería una simulación contradictoria.
        if (jugadores.isEmpty()
                || jugadores.stream().anyMatch(j -> j.bando() != bando))
            throw new IllegalArgumentException("Plantilla de equipo inválida");
    }

    // Expone la identidad del equipo.
    public Bando bando() { return bando; }
    // Consulta la alineación sin permitir agregar o retirar sus miembros.
    public List<Jugador> jugadores() { return jugadores; }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   Equipos: CT (Astra, Nilo) vs T (Rook, Vega)
