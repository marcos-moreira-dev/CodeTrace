// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — rescate de NPC y marcador de una partida virtual.
// Glosario: CT/T = bandos; MP9 = subfusil como objeto virtual; eco = ahorro.

#pragma once
#include "../command/Comandos.hpp"
#include <string>
#include <vector>
namespace cs {
// Estados discretos del objetivo virtual en la máquina de estados simplificada.
enum class EstadoRehen { Retenido, Escoltado, Rescatado };
// Ficha de inventario que contiene identificación, categoría y costo virtual.
struct ObjetoVirtual {
    std::string nombre, categoria;
    int precio;
};
// Entidad que conserva su identidad, saldo e inventario durante la partida.
class Jugador {
    std::vector<ObjetoVirtual> inventario_;
    int creditos_ = 1600;
    int vida_ = 100, armadura_ = 35;
public:
    const std::string alias, bando;
    // Fija la identidad de la entidad al construirla.
    Jugador(std::string alias, std::string bando);
    // Consulta el saldo sin modificar el modelo.
    int creditos() const { return creditos_; }
    // Consulta el atributo temporal de vida.
    int vida() const { return vida_; }
    // Consulta el atributo temporal de armadura.
    int armadura() const { return armadura_; }
    // Expone el inventario por referencia constante, evitando una copia.
    const std::vector<ObjetoVirtual>& inventario() const { return inventario_; }
    // Operación del modelo que valida una modificación del inventario.
    bool comprar(const ObjetoVirtual& item);
    // Reinicia vida y armadura sin perder saldo ni inventario.
    void preparar_ronda();
    // Incorpora la recompensa ficticia al saldo de la sesión.
    void recompensar() { creditos_ += 300; }
};
// Entidad virtual que encapsula el estado y progreso abstracto del objetivo.
class Rehen {
    const int calma_inicial_;
    EstadoRehen estado_ = EstadoRehen::Retenido;
    int calma_, progreso_ = 0;
    std::string escolta_;
public:
    // NPC del modo rescate, con ficha persistente durante la partida.
    const std::string nombre, ubicacion;
    const int integridad;
    // Establece la identidad y los atributos iniciales del NPC.
    Rehen(std::string nombre, std::string ubicacion, int integridad, int calma);
    // Consulta la calma actual del NPC.
    int calma() const { return calma_; }
    // Consulta el progreso abstracto del objetivo.
    int progreso() const { return progreso_; }
    // Consulta el alias asociado al objetivo sin copiar la cadena.
    const std::string& escolta() const { return escolta_; }
    // Consulta el estado actual de la máquina de estados.
    EstadoRehen estado() const { return estado_; }
    // Restablece el objetivo para una nueva ronda.
    void reiniciar();
    // Valida y actualiza la transición abstracta del objetivo.
    void rescatar(const Jugador& jugador);
};
// Modelo de sesión que reúne entidades, marcador, reloj e historial.
struct Partida {
    std::string mapa;
    std::vector<Jugador> ct, t;
    std::vector<Rehen> rehenes;
    Marcador marcador{};
    std::vector<std::string> historial{};
    int reloj = 115;
    // Restablece el reloj y los atributos temporales de las entidades.
    void iniciar_ronda();
    // Actualiza el marcador y añade el resultado al historial.
    void registrar(const std::string& ganador, const std::string& motivo);
};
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
