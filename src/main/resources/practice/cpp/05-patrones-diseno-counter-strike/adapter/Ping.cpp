// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe adapter
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — ping = latencia de la conexión al servidor.
// Patrón: Adapter.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Ping.hpp"

namespace cs {

// Traduce la unidad del proveedor legado a milisegundos para la presentación.
std::string AdaptadorPing::mostrar() const {
        return "Ping: " + std::to_string(origen_.microsegundos() / 1000) + " ms";
    }

// Comprueba la traducción de unidades sin modificar el proveedor existente.
void demo_adapter() {
    TelemetriaLegada servidor;
    std::cout << AdaptadorPing(servidor).mostrar() << '\n';
}

} // namespace cs

// Salida esperada:
//   Ping: 42 ms
