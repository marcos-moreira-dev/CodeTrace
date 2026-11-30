// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

/**
 * Describe un escenario virtual, no un archivo ni una imagen del juego.
 * cs_office es un mapa conocido del modo rescate de Counter-Strike.
 * Sus zonas son etiquetas narrativas inventadas para este ejercicio.
 *
 * duracionRondaSegundos es una regla simplificada de nuestro simulador,
 * NO una afirmación de que todas las versiones del juego usen ese tiempo.
 */
public record MapaPartida(String codigo, String nombre,
                          String zonaRehenes, String zonaSegura,
                          int duracionRondaSegundos) {
    // Valida los datos de configuración requeridos para iniciar el escenario simulado.
    public MapaPartida {
        // El modo rescate necesita un escenario identificado, una zona de
        // objetivos, un destino de evacuación y un reloj inicial positivo.
        if (codigo == null || codigo.isBlank()
                || nombre == null || nombre.isBlank()
                || zonaRehenes == null || zonaRehenes.isBlank()
                || zonaSegura == null || zonaSegura.isBlank()
                || duracionRondaSegundos <= 0)
            throw new IllegalArgumentException("Mapa inválido");
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   Mapa: cs_office | Rescate de rehenes | Rondas: 3
//   --- RONDA 1 | Reloj: 115 s ---
