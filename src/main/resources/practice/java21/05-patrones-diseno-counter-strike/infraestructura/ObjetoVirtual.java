// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

/**
 * Elemento del inventario de un jugador ficticio de Counter-Strike.
 *
 * "MP9" es el nombre de un subfusil del videojuego. Aquí es solamente
 * un objeto con nombre, categoría, coste en créditos y un contador
 * imaginario de capacidad. No se modela el uso de armas reales.
 *
 * @param nombre etiqueta visible en el inventario
 * @param categoria familia del objeto, p. ej. "subfusil"
 * @param precio coste en créditos del videojuego, no en dólares
 * @param capacidadVirtual contador ilustrativo de la interfaz del juego
 */
public record ObjetoVirtual(String nombre, String categoria,
                            int precio, int capacidadVirtual) {
    // Garantiza que la ficha inmutable contenga datos válidos para el inventario y la economía del ejemplo.
    public ObjetoVirtual {
        // La tienda no admite fichas sin nombre/categoría ni costes
        // negativos: comprar una ficha no debe aumentar los créditos.
        if (nombre == null || nombre.isBlank()
                || categoria == null || categoria.isBlank()
                || precio < 0 || capacidadVirtual < 0)
            throw new IllegalArgumentException("Ficha de inventario inválida");
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   [TIENDA] Astra añadió MP9 | créditos=950 | capacidad ilustrativa=30
