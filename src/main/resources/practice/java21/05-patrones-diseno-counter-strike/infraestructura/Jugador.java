// CodeTrace | Referencia: Java 21 LTS / JDK 21
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Compilar: javac --release 21 -encoding UTF-8 -d . MainCounterStrike.java abstract-factory/EtiquetaInventario.java abstract-factory/EtiquetaMarcador.java abstract-factory/FabricaHud.java abstract-factory/FabricaHudClara.java abstract-factory/FabricaHudOscura.java abstract-factory/InventarioClaro.java abstract-factory/InventarioOscuro.java abstract-factory/MarcadorClaro.java abstract-factory/MarcadorOscuro.java adapter/AdaptadorPing.java adapter/TelemetriaLegada.java adapter/VistaPing.java builder/ConfiguracionSala.java builder/ConfiguradorSala.java chain-of-responsibility/AvisoRonda.java chain-of-responsibility/ManejadorAviso.java chain-of-responsibility/ManejadorInventario.java chain-of-responsibility/ManejadorReconocimiento.java chain-of-responsibility/ManejadorRescate.java chain-of-responsibility/TipoAviso.java command/ComandoMarcador.java command/MarcadorPartida.java command/SumarRondaCt.java composite/ArchivoMapa.java composite/CarpetaMapa.java composite/RecursoMapa.java decorator/AvisoBase.java decorator/AvisoDeRonda.java decorator/AvisoEquipo.java decorator/AvisoUrgente.java decorator/DecoradorAviso.java facade/FachadaCounterStrike.java factory-method/CreadorCsv.java factory-method/CreadorReporte.java factory-method/CreadorTexto.java factory-method/ExportadorCsv.java factory-method/ExportadorResultado.java factory-method/ExportadorTexto.java infraestructura/Bando.java infraestructura/ControladorPartida.java infraestructura/Equipo.java infraestructura/EstadoPartida.java infraestructura/EstadoRehen.java infraestructura/Jugador.java infraestructura/MapaPartida.java infraestructura/ObjetoVirtual.java infraestructura/Rehen.java infraestructura/VistaConsola.java observer/MarcadorRonda.java observer/ObservadorPuntuacion.java observer/PantallaEspectador.java strategy/GestorEconomia.java strategy/PoliticaCompra.java strategy/PoliticaEco.java strategy/PoliticaEquipo.java
// Ejecutar: java -cp . codetrace.practica.counterstrike.MainCounterStrike
// Dominio: Counter-Strike, simulador narrativo de 3 rondas automáticas.
// Glosario: CT = antiterroristas; T = terroristas; PV = vida del jugador.
// Patrón de organización: infraestructura MVC, no un nuevo patrón GoF.
package codetrace.practica.counterstrike.infraestructura;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Modelo de un jugador de Counter-Strike durante una partida ficticia.
 * Además del alias y su bando, guarda puntos de vida (PV), armadura
 * ilustrativa, créditos del videojuego e inventario.
 *
 * El inventario se expone como una copia inmodificable para que otra clase
 * no pueda alterar créditos o añadir objetos saltándose comprar().
 */
public final class Jugador {
    private final String alias;
    private final Bando bando;
    // Una lista mutable representa las fichas de equipamiento adquirido
    // durante la partida. Se modifica a través de comprar(), no del HUD.
    private final List<ObjetoVirtual> inventario = new ArrayList<>();
    private int vida = 100;
    private int armadura = 35;
    private int creditos;

    // Construye una entidad con identidad, equipo y saldo inicial válido.
    public Jugador(String alias, Bando bando, int creditos) {
        if (alias == null || alias.isBlank() || creditos < 0)
            throw new IllegalArgumentException("Jugador inválido");
        this.alias = alias;
        this.bando = Objects.requireNonNull(bando, "bando");
        this.creditos = creditos;
    }

    public String alias() { return alias; }
    public Bando bando() { return bando; }
    public int vida() { return vida; }
    public int armadura() { return armadura; }
    public int creditos() { return creditos; }
    // Entrega una instantánea de los objetos adquiridos, evitando modificaciones externas a la colección.
    public List<ObjetoVirtual> inventario() { return List.copyOf(inventario); }

    // Restablece atributos temporales conservando los datos persistentes de la sesión.
    public void prepararRonda() {
        // Los PV y la armadura se reinician, como simplificación de una ronda;
        // créditos y objetos NO se reinician para mostrar progreso económico.
        vida = 100;
        armadura = 35;
    }

    // Modifica un contador del personaje simulado preservando su límite inferior.
    public void actualizarVidaVirtual(int puntos) {
        if (puntos < 0) throw new IllegalArgumentException("Puntos negativos");
        // Solo actualiza el contador de PV del personaje digital.
        vida = Math.max(0, vida - puntos);
    }

    // Valida saldo y aplica conjuntamente el cambio de créditos e inventario en el modelo secuencial.
    public boolean comprar(ObjetoVirtual objeto) {
        Objects.requireNonNull(objeto, "objeto");
        // Una compra solo tiene efecto si el jugador conserva suficientes
        // créditos. Rechazarla no cambia ni saldo ni inventario.
        if (creditos < objeto.precio()) return false;
        // La compra virtual reduce el saldo y registra la ficha del objeto.
        // El HUD podrá consultar después el nombre que realmente compró.
        creditos -= objeto.precio();
        inventario.add(objeto);
        return true;
    }

    // Registra una incorporación válida al saldo virtual.
    public void recibirCreditos(int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("Créditos negativos");
        creditos += cantidad;
    }
}

// Salida esperada:
// Extracto de la simulación integrada con semilla 42.
//   [ECONOMÍA] Eco: guardar 1600 créditos
//   [TIENDA] Astra añadió MP9 | créditos=950 | capacidad ilustrativa=30
//   [ESTADO] tiempo restante=0 s | créditos de Astra=1250
