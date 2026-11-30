// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike; narración de una partida ficticia de rescate.
// Glosario: HUD = indicadores de pantalla; CT/T = equipos; PV = puntos de vida.
// Patrón de organización: MVC. Esta VISTA imprime texto sin alterar la partida.
package codetrace.practica.counterstrike.infraestructura;

import java.util.stream.Collectors;

/**
 * VISTA de consola: convierte el estado de la simulación en una narración.
 *
 * No decide quién gana, no actualiza créditos ni elige rehenes. Son tareas
 * del controlador y del modelo. Cambiar aquí la redacción o el formato
 * NO debe cambiar la partida. No hay Scanner ni entrada del usuario.
 */
public final class VistaConsola {
    // Presenta la configuración inicial consultando el modelo, sin modificarlo.
    public void presentar(EstadoPartida partida, long semilla) {
        System.out.println("=== COUNTER-STRIKE | PARTIDA DIDÁCTICA ===");
        System.out.println("Semilla: " + semilla + " (misma semilla = misma secuencia)");
        System.out.println("Mapa: " + partida.mapa().codigo()
                + " | Rescate de rehenes | Rondas: " + partida.configuracion().rondas());
        // Recorremos la lista de jugadores para presentar sus alias; no
        // imprimimos sus objetos directamente (eso daría un toString poco útil).
        String ct = partida.ct().jugadores().stream()
                .map(Jugador::alias).collect(Collectors.joining(", "));
        String t = partida.t().jugadores().stream()
                .map(Jugador::alias).collect(Collectors.joining(", "));
        System.out.println("Equipos: CT (" + ct + ") vs T (" + t + ")");
        System.out.println("Rehenes registrados: " + partida.rehenes().size());
    }

    // Formatea mensajes de distintos subsistemas mediante una convención común.
    public void evento(String categoria, String descripcion) {
        // Una etiqueta permite distinguir un aviso de red de uno de economía.
        System.out.println("[" + categoria + "] " + descripcion);
    }

    // Presenta el número de ronda y el reloj inicial registrado por el modelo.
    public void abrirRonda(EstadoPartida partida) {
        System.out.println();
        System.out.println("--- RONDA " + partida.rondaActual()
                + " | Reloj: " + partida.segundosRestantes() + " s ---");
    }

    // Proyecta los atributos del personaje virtual a una representación textual.
    public void fichaRehen(Rehen rehen) {
        // La consola muestra la ficha del NPC que ya está en memoria.
        // Ubicación significa su lugar de aparición; progreso y estado
        // cuentan si llegó a la extracción. La vista no mueve al personaje.
        evento("REHÉN", rehen.nombre() + " | ubicación=" + rehen.ubicacion()
                + " | calma=" + rehen.calma() + "/100"
                + " | integridad=" + rehen.integridad() + "/100"
                + " | escolta=" + rehen.escolta()
                + " | progreso=" + rehen.progreso() + "%"
                + " | estado=" + rehen.estado());
    }

    // Muestra la puntuación consultando el estado de partida.
    public void marcador(EstadoPartida partida) {
        System.out.println("Marcador: CT " + partida.puntosCt()
                + " - " + partida.puntosT() + " T");
    }

    // Presenta el resultado final y los registros históricos conservados por el modelo.
    public void cerrarPartida(EstadoPartida partida) {
        System.out.println();
        System.out.println("=== FIN DE LA PARTIDA ===");
        marcador(partida);
        String resultado = partida.puntosCt() == partida.puntosT() ? "Empate"
                : partida.puntosCt() > partida.puntosT() ? "Gana CT" : "Gana T";
        System.out.println("Resultado: " + resultado);

        // Este ciclo recorre el historial, UNA entrada por ronda. El modelo
        // conserva el motivo de cada victoria para poder explicarla después.
        for (String registro : partida.historial())
            System.out.println("  " + registro);
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   === COUNTER-STRIKE | PARTIDA DIDÁCTICA ===
//   Semilla: 42 (misma semilla = misma secuencia)
//   === FIN DE LA PARTIDA ===
//   Resultado: Gana CT
