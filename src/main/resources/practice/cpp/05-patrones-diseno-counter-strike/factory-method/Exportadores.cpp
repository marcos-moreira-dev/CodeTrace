// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe factory-method
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — publicar puntuación CT como texto o CSV.
// Patrón: Factory Method.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Exportadores.hpp"

namespace cs {

// Define el flujo común de publicación usando el producto funcional elegido por la subclase.
std::string CreadorReporte::publicar(int puntos) const {
        // Las variantes eligen el exportador; el flujo publicar es común.
        return crear()(puntos);
    }

// Selecciona la representación textual mediante una función invocable.
Exportador CreadorTexto::crear() const {
        return [](int p) { return "CT=" + std::to_string(p); };
    }

// Selecciona la representación tabular del mismo dato.
Exportador CreadorCsv::crear() const {
        return [](int p) { return "equipo,rondas;CT," + std::to_string(p); };
    }

// Compara dos creadores mediante la misma operación de publicación.
void demo_factory_method() {
    std::cout << "Texto: " << CreadorTexto().publicar(7) << '\n';
    std::cout << "CSV: " << CreadorCsv().publicar(7) << '\n';
}

} // namespace cs

// Salida esperada:
//   Texto: CT=7
//   CSV: equipo,rondas;CT,7
