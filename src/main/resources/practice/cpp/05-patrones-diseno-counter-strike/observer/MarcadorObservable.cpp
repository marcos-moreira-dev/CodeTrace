// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe observer
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — notificar a los HUD de espectadores.
// Patrón: Observer.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "MarcadorObservable.hpp"

namespace cs {

// Registra una reacción para futuras publicaciones del marcador.
void MarcadorObservable::suscribir(Receptor receptor) { observadores_.push_back(std::move(receptor)); }

// Distribuye los datos sincrónicamente a todos los suscriptores.
void MarcadorObservable::anotar(const std::string& equipo, int puntos) const {
        // El marcador entrega el dato a todos, no elige un responsable único.
        for (const auto& receptor : observadores_) receptor(equipo, puntos);
    }

// Conecta una reacción de presentación y publica dos datos de prueba.
void demo_observer() {
    MarcadorObservable marcador;
    marcador.suscribir([](const std::string& equipo, int puntos) {
        std::cout << "HUD: " << equipo << "=" << puntos << '\n';
    });
    marcador.anotar("CT", 2);
    marcador.anotar("T", 1);
}

} // namespace cs

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
