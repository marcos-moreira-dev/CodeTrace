// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe strategy
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — eco = fase de ahorro de créditos virtuales.
// Patrón: Strategy.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Economia.hpp"

namespace cs {

// Representa una política ficticia de ahorro.
std::string eco(int p) { return "Eco: guardar " + std::to_string(p) + " créditos"; }

// Representa una política alternativa de asignación de créditos virtuales.
std::string equipo(int p) { return "Equipo: asignar " + std::to_string(p) + " créditos virtuales"; }

// Sustituye la función de decisión sin cambiar la interfaz del contexto.
void Economia::cambiar(std::function<std::string(int)> politica) { politica_ = std::move(politica); }

// Delega la representación de la decisión a la política actual.
std::string Economia::plan(int creditos) const { return politica_(creditos); }

// Comprueba el intercambio de políticas con una misma entrada.
void demo_strategy() {
    Economia economia(eco);
    std::cout << economia.plan(1500) << '\n';
    // Cambia la función invocada, no el saldo del personaje virtual.
    economia.cambiar(equipo);
    std::cout << economia.plan(1500) << '\n';
}

} // namespace cs

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
