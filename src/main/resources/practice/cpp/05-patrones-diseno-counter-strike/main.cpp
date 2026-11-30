// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe
// Sin argumentos: partida completa. Con un argumento: demostración del patrón indicado.
// Ejemplo: main.exe observer
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — rescate de NPC y marcador de una partida virtual.
// Glosario: CT/T = bandos; MP9 = subfusil como objeto virtual; eco = ahorro.

#include "facade/Fachada.hpp"
#include "abstract-factory/FamiliasHud.hpp"
#include "adapter/Ping.hpp"
#include "builder/Sala.hpp"
#include "chain-of-responsibility/Cadena.hpp"
#include "command/Comandos.hpp"
#include "composite/Recursos.hpp"
#include "decorator/Avisos.hpp"
#include "factory/Chat.hpp"
#include "factory-method/Exportadores.hpp"
#include "observer/MarcadorObservable.hpp"
#include "strategy/Economia.hpp"
#include "strategy-puntuacion/Reglas.hpp"
#include "template-method/Reportes.hpp"
#include <map>
// Punto de composición: sin argumentos ejecuta la fachada; con un nombre despacha una demostración independiente.
int main(int argc, char** argv) {
    using namespace cs;
    // Sin argumentos no se solicita entrada: se imprime la partida completa.
    if (argc == 1) {
        FachadaCounterStrike().jugar_partida();
        return 0;
    }
    // El mapa de callbacks permite ejecutar cada patrón sin recompilar otro main.
    const std::map<std::string, void(*)()> patrones{
        {"abstract-factory", demo_abstract_factory}, {"adapter", demo_adapter},
        {"builder", demo_builder}, {"chain-of-responsibility", demo_cadena},
        {"command", demo_command}, {"composite", demo_composite},
        {"decorator", demo_decorator}, {"factory", demo_factory},
        {"factory-method", demo_factory_method}, {"observer", demo_observer},
        {"strategy", demo_strategy}, {"strategy-puntuacion", demo_puntuacion},
        {"template-method", demo_template}
    };
    // Busca el nombre solicitado sin crear una entrada nueva en el mapa.
    const auto it = patrones.find(argv[1]);
    if (it == patrones.end()) {
        std::cerr << "Patrón desconocido\n";
        return 1;
    }
    // Invoca el callback registrado para el patrón encontrado.
    it->second();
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
