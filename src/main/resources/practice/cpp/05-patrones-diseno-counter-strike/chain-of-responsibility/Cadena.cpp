// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe chain-of-responsibility
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — avisos de rescate, minimapa e inventario virtual.
// Patrón: Chain of Responsibility.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Cadena.hpp"

namespace cs {

// Transfiere la propiedad del sucesor y devuelve una referencia para encadenar otro eslabón.
Manejador& Manejador::enlazar(std::unique_ptr<Manejador> otro) {
        // La cadena posee el siguiente eslabón; no usamos delete manual.
        siguiente_ = std::move(otro);
        return *siguiente_;
    }

// Resuelve la categoría asignada o delega al sucesor sin exponer la cadena al cliente.
std::string Manejador::atender(const Aviso& aviso) const {
        if (aviso.tipo == tipo_) return prefijo_ + ": " + aviso.detalle;
        // El mismo aviso se pasa por referencia hasta que alguien lo reconoce.
        return siguiente_ ? siguiente_->atender(aviso) : "Sin responsable: " + aviso.detalle;
    }

// Compone el orden de responsabilidades y entrega la raíz propietaria.
std::unique_ptr<Manejador> crear_cadena() {
    auto primero = std::make_unique<Manejador>("rehen", "Rescate");
    primero->enlazar(std::make_unique<Manejador>("rival", "Reconocimiento"))
           .enlazar(std::make_unique<Manejador>("equipo", "Inventario"));
    return primero;
}

// Comprueba la clasificación de eventos y el caso sin responsable compatible.
void demo_cadena() {
    auto cadena = crear_cadena();
    // Son eventos de la partida; todos atraviesan el mismo punto de entrada.
    const std::vector<Aviso> avisos{
        {"rehen", "rehén virtual liberado"}, {"rival", "rival marcado en el minimapa"},
        {"equipo", "MP9 registrado como objeto virtual"}, {"otro", "evento del servidor no reconocido"}};
    for (const auto& aviso : avisos) std::cout << cadena->atender(aviso) << '\n';
}

} // namespace cs

// Salida esperada:
//   Rescate: rehén virtual liberado
//   Reconocimiento: rival marcado en el minimapa
//   Inventario: MP9 registrado como objeto virtual
//   Sin responsable: evento del servidor no reconocido
