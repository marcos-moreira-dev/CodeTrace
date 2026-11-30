// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe factory
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — mensajes del chat de equipo.
// Patrón: Simple Factory.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Chat.hpp"

namespace cs {

// Implementa la representación concreta del mensaje virtual.
std::string MensajeChat::mostrar() const { return "Chat de equipo: " + contenido_; }

// Centraliza la construcción del mensaje y lo entrega mediante su contrato abstracto.
std::unique_ptr<MensajeSala> crear_aviso(std::string texto) {
    // El cliente posee un mensaje mediante el contrato abstracto.
    return std::make_unique<MensajeChat>(std::move(texto));
}

// Consume un mensaje creado por la fábrica sin construir directamente su clase concreta.
void demo_factory() { std::cout << crear_aviso("Ronda iniciada")->mostrar() << '\n'; }

} // namespace cs

// Salida esperada:
//   Chat de equipo: Ronda iniciada
