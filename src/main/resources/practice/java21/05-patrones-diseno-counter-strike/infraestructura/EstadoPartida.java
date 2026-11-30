// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

import codetrace.practica.counterstrike.builder.ConfiguracionSala;
import codetrace.practica.counterstrike.command.MarcadorPartida;
import codetrace.practica.counterstrike.command.SumarRondaCt;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * MODELO de MVC: el lugar donde realmente viven los datos.
 *
 * El controlador decide qué suceso ocurre, esta clase registra sus
 * consecuencias y la vista solo consulta el resultado. De esa forma,
 * cambiar los mensajes de consola no modifica las reglas del marcador.
 */
public final class EstadoPartida {
    private final ConfiguracionSala configuracion;
    private final MapaPartida mapa;
    private final Equipo ct;
    private final Equipo t;
    private final List<Rehen> rehenes;
    private final List<String> historial = new ArrayList<>();
    private final MarcadorPartida marcadorCt = new MarcadorPartida();
    private int puntosT;
    private int rondaActual;
    private int segundosRestantes;

    // Reúne la configuración y las entidades de una sesión y valida su consistencia inicial.
    public EstadoPartida(ConfiguracionSala configuracion, MapaPartida mapa,
                         Equipo ct, Equipo t, List<Rehen> rehenes) {
        this.configuracion = Objects.requireNonNull(configuracion);
        this.mapa = Objects.requireNonNull(mapa);
        this.ct = Objects.requireNonNull(ct);
        this.t = Objects.requireNonNull(t);
        // Conservamos la relación de NPC asignados al mapa. List.copyOf
        // impide añadir o retirar objetivos desde fuera, pero los Rehen
        // que contiene son las mismas referencias mutables de la partida.
        this.rehenes = List.copyOf(rehenes);
        if (ct.bando() != Bando.CT || t.bando() != Bando.T || rehenes.isEmpty())
            throw new IllegalArgumentException("Partida mal configurada");
    }

    public ConfiguracionSala configuracion() { return configuracion; }
    public MapaPartida mapa() { return mapa; }
    public Equipo ct() { return ct; }
    public Equipo t() { return t; }
    public List<Rehen> rehenes() { return rehenes; }
    public int rondaActual() { return rondaActual; }
    public int segundosRestantes() { return segundosRestantes; }
    public int puntosCt() { return marcadorCt.rondasCt(); }
    public int puntosT() { return puntosT; }
    // Expone una instantánea del historial sin permitir que el consumidor altere los resultados.
    public List<String> historial() { return List.copyOf(historial); }

    // Avanza la sesión a la siguiente ronda y reinicia el estado que pertenece únicamente a esa ronda.
    public void iniciarRonda(int numero) {
        if (numero != rondaActual + 1 || numero > configuracion.rondas())
            throw new IllegalArgumentException("Número de ronda incorrecto");
        rondaActual = numero;
        segundosRestantes = mapa.duracionRondaSegundos();

        // Como se reinicia el escenario al comenzar la ronda siguiente,
        // recorremos TODOS los NPC registrados y restauramos cada objetivo.
        // El historial de rescates anteriores no se borra: pertenece a
        // la partida completa, igual que el marcador y los créditos.
        for (Rehen rehen : rehenes) rehen.reiniciar();

        // Los jugadores también recuperan sus atributos iniciales de ronda.
        // Sus inventarios y créditos se conservan en este ejemplo didáctico.
        for (Jugador jugador : ct.jugadores()) jugador.prepararRonda();
        for (Jugador jugador : t.jugadores()) jugador.prepararRonda();
    }

    // Actualiza el reloj lógico de la simulación sin bloquear el hilo.
    public void avanzarReloj(int segundos) {
        if (segundos < 0) throw new IllegalArgumentException("Tiempo negativo");
        // El HUD no puede mostrar tiempo negativo cuando termina la ronda.
        // Por ello limitamos el reloj a cero tras descontar el tiempo.
        segundosRestantes = Math.max(0, segundosRestantes - segundos);
    }

    // Registra una sola resolución por ronda, modifica el marcador y conserva su motivo.
    public void registrarVictoria(Bando ganador, String motivo) {
        Objects.requireNonNull(ganador, "ganador");
        if (motivo == null || motivo.isBlank())
            throw new IllegalArgumentException("Falta motivo de victoria");
        if (rondaActual == 0 || historial.size() >= rondaActual)
            throw new IllegalStateException("Ronda inexistente o ya registrada");

        if (ganador == Bando.CT) {
            // Reutilizamos un COMANDO existente para modificar el marcador CT.
            // La operación podría deshacerse sin cambiar esta clase.
            new SumarRondaCt(marcadorCt).ejecutar();
        } else {
            puntosT++; // El contador T es directo: aquí no necesitamos deshacer.
        }
        // Guardamos una descripción inmutable del resultado (por ejemplo,
        // rescate de Elena), no una referencia a un Rehen que se reiniciará.
        // Así el resumen final conserva el acontecimiento de cada ronda.
        historial.add("Ronda " + rondaActual + ": "
                + ganador.name() + " — " + motivo);
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   Marcador: CT 1 - 0 T
//   Marcador: CT 1 - 1 T
//   Marcador: CT 2 - 1 T
