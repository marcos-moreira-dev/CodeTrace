// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — rescate de NPC y marcador de una partida virtual.
// Glosario: CT/T = bandos; MP9 = subfusil como objeto virtual; eco = ahorro.

#include "Modelo.hpp"
#include <algorithm>
#include <stdexcept>
#include <utility>
namespace cs {
// Inicializa la identidad estable de la entidad.
Jugador::Jugador(std::string alias, std::string bando)
    : alias(std::move(alias)), bando(std::move(bando)) {}
// Aplica la regla de saldo del inventario virtual; el rechazo conserva el estado anterior.
bool Jugador::comprar(const ObjetoVirtual& item) {
    // La ficha MP9 es un objeto virtual. Si faltan créditos, no se modifica nada.
    if (item.precio < 0 || creditos_ < item.precio) return false;
    creditos_ -= item.precio;
    inventario_.push_back(item);
    return true;
}
// Restablece atributos temporales sin borrar créditos ni inventario.
void Jugador::preparar_ronda() { vida_ = 100; armadura_ = 35; }
// Inicializa la ficha del personaje virtual y conserva su valor inicial de calma.
Rehen::Rehen(std::string nombre, std::string ubicacion, int integridad, int calma)
    : calma_inicial_(calma), calma_(calma), nombre(std::move(nombre)),
      ubicacion(std::move(ubicacion)), integridad(integridad) {}
// Restablece los atributos del objetivo para una nueva ronda conservando su identidad.
void Rehen::reiniciar() {
    // Elena y Omar conservan sus fichas; solo vuelve a estar pendiente el objetivo.
    estado_ = EstadoRehen::Retenido; calma_ = calma_inicial_;
    progreso_ = 0; escolta_.clear();
}
// Aplica una transición abstracta de estado validando sus precondiciones.
void Rehen::rescatar(const Jugador& jugador) {
    if (jugador.bando != "CT" || estado_ != EstadoRehen::Retenido)
        throw std::logic_error("Escolta inválida");
    escolta_ = jugador.alias;
    calma_ = std::min(100, calma_ + 12);
    estado_ = EstadoRehen::Escoltado;
    // Estado abstracto del NPC; no representa coordenadas ni rutas reales.
    progreso_ = 100; estado_ = EstadoRehen::Rescatado;
}
// Reinicia los datos temporales de todas las entidades de la sesión.
void Partida::iniciar_ronda() {
    reloj = 115;
    // auto& modifica las fichas reales, a diferencia de auto por valor.
    for (auto& jugador : ct) jugador.preparar_ronda();
    for (auto& jugador : t) jugador.preparar_ronda();
    for (auto& rehen : rehenes) rehen.reiniciar();
}
// Actualiza la puntuación y conserva un registro textual del resultado.
void Partida::registrar(const std::string& ganador, const std::string& motivo) {
    if (ganador == "CT") SumarCt(marcador).ejecutar();
    else ++marcador.t;
    // El texto del resultado sobrevive al reinicio del NPC.
    historial.push_back(ganador + ": " + motivo);
}
}

// Salida esperada:
//   === COUNTER-STRIKE | PARTIDA DIDÁCTICA ===
//   Mapa: cs_office | Rondas: 3 | Ping: 42 ms
//   Equipos: CT (Astra, Nilo) vs T (Rook, Vega)
//   Mapas registrados: 2
//   --- RONDA 1 ---
//   Eco: guardar 1600 créditos
//   Rescate: Elena llegó a la zona de extracción
//   Rehén Elena: RESCATADO | escolta=Astra | calma=50 | integridad=92
//   Marcador: CT 1 - 0 T
//   --- RONDA 2 ---
//   Equipo: asignar 1900 créditos virtuales
//   Inventario: MP9 registrado como objeto virtual
//   Tiempo agotado sin rescate
//   Marcador: CT 1 - 1 T
//   --- RONDA 3 ---
//   Eco: guardar 1250 créditos
//   Rescate: Omar llegó a la zona de extracción
//   Rehén Omar: RESCATADO | escolta=Astra | calma=36 | integridad=86
//   Marcador: CT 2 - 1 T
//   === FIN DE LA PARTIDA ===
//   Resultado: Gana CT
//   Créditos Astra: 1550
//   Reporte: CT=2
