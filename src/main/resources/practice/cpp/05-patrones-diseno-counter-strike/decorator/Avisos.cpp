// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe decorator
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — etiquetas de ronda y urgencia de un aviso.
// Patrón: Decorator.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Avisos.hpp"

namespace cs {

// Construye un envoltorio funcional que añade una etiqueta al resultado de la operación original.
AvisoEquipo urgente(AvisoEquipo aviso) {
    // Captura por valor: el aviso anterior sobrevive al retorno de la función.
    return [aviso = std::move(aviso)] { return "[URGENTE] " + aviso(); };
}

// Añade información de ronda manteniendo el contrato invocable del componente envuelto.
AvisoEquipo de_ronda(AvisoEquipo aviso, int ronda) {
    return [aviso = std::move(aviso), ronda] {
        return "[RONDA " + std::to_string(ronda) + "] " + aviso();
    };
}

// Compone dos decoradores funcionales sin modificar el aviso original.
void demo_decorator() {
    auto mensaje = de_ronda(urgente([] { return std::string("Rehén virtual rescatado"); }), 12);
    std::cout << mensaje() << '\n';
}

} // namespace cs

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
