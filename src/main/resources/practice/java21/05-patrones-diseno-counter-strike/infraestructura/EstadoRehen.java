// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

/**
 * Estado de un personaje no jugable (NPC) en el modo rescate:
 * RETENIDO: está todavía en el escenario sin escolta asignada.
 * ESCOLTADO: un personaje CT está acompañándolo hacia la zona segura.
 * RESCATADO: alcanzó el 100 % del trayecto virtual de la simulación.
 *
 * Es un modelo narrativo sencillo, sin animaciones ni rutas de IA.
 */
public enum EstadoRehen { RETENIDO, ESCOLTADO, RESCATADO }

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   [REHÉN] Elena | ubicación=Archivo de oficinas | calma=50/100 | integridad=92/100 | escolta=Astra | progreso=100% | estado=RESCATADO
//   [REHÉN] Omar | ubicación=Sala de juntas | calma=36/100 | integridad=86/100 | escolta=Astra | progreso=100% | estado=RESCATADO
