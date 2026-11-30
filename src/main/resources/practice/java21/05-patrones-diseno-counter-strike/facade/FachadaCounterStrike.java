// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, inicio de una sesión automática de rescate.
// Patrón: Facade (Fachada); interfaz sencilla ante el subsistema de partida.
// Glosario: NPC = personaje no jugable; HUD = información de pantalla.
package codetrace.practica.counterstrike.facade;

import codetrace.practica.counterstrike.infraestructura.ControladorPartida;
import codetrace.practica.counterstrike.infraestructura.EstadoPartida;
import codetrace.practica.counterstrike.infraestructura.VistaConsola;

/**
 * Fachada del simulador: el cliente pide jugar una partida de Counter-Strike
 * sin tener que ensamblar por separado los subsistemas del modelo y la vista.
 *
 * Facade no reemplaza MVC ni decide quién gana. Su responsabilidad consiste
 * en ofrecer una operación de alto nivel para iniciar una sesión completa.
 * MainCounterStrike es el cliente real de este patrón.
 */
public final class FachadaCounterStrike {
    // Ofrece al cliente una operación de alto nivel y encapsula el ensamblaje de una sesión completa.
    public EstadoPartida jugarPartida(long semilla) {
        // Cada llamada abre una sesión nueva: la vista relatará los hechos
        // y el controlador creará los equipos, rehenes y marcador en memoria.
        // Así no se mezclan los créditos ni rescates de partidas anteriores.
        VistaConsola vista = new VistaConsola();

        // El controlador recibe la vista y una semilla para que los
        // desenlaces de las rondas sean reproducibles al probar el código.
        ControladorPartida controlador = new ControladorPartida(vista, semilla);

        // Delegamos el ciclo completo al controlador. Al terminar devolvemos
        // el modelo final por si otro cliente quiere consultar el marcador
        // o el historial, sin tener que interpretar las líneas de consola.
        return controlador.simular();
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   === COUNTER-STRIKE | PARTIDA DIDÁCTICA ===
//   [CADENA] Rescate: Elena llegó a Zona de extracción
//   Marcador: CT 1 - 0 T
//   Marcador: CT 1 - 1 T
//   [CADENA] Rescate: Omar llegó a Zona de extracción
//   Marcador: CT 2 - 1 T
//   Resultado: Gana CT
