// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe strategy-puntuacion
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — puntuaciones ficticias de torneos.
// Patrón: Strategy.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Reglas.hpp"

namespace cs {

// Delega el cálculo a la estrategia recibida sin conocer su fórmula.
int puntos(int victorias, const std::function<int(int)>& regla) {
    return regla(victorias);
}

// Compara dos políticas ficticias sobre la misma cantidad de victorias.
void demo_puntuacion() {
    // Dos políticas inventadas, no reglas oficiales del juego.
    std::cout << "Casual: " << puntos(2, [](int v) { return v * 2; }) << " puntos\n";
    std::cout << "Competitivo: " << puntos(2, [](int v) { return v * 3; }) << " puntos\n";
}

} // namespace cs

// Salida esperada:
//   Casual: 4 puntos
//   Competitivo: 6 puntos
