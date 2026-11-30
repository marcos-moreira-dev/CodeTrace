// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe abstract-factory
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — HUD de marcador e inventario con temas compatibles.
// Patrón: Abstract Factory.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "FamiliasHud.hpp"

namespace cs {

// Representa la puntuación según el tema de su familia.
std::string MarcadorTema::mostrar(int p) const {
        return "[" + tema_ + "] CT=" + std::to_string(p);
    }

// Representa el elemento virtual siguiendo el mismo estilo visual.
std::string InventarioTema::mostrar(const std::string& item) const {
        return "[" + tema_ + "] equipo=" + item;
    }

// Entrega un producto marcador compatible con el tema seleccionado.
std::unique_ptr<EtiquetaMarcador> FamiliaTema::marcador() const {
        return std::make_unique<MarcadorTema>(tema_);
    }

// Entrega el segundo tipo de producto de la familia.
std::unique_ptr<EtiquetaInventario> FamiliaTema::inventario() const {
        return std::make_unique<InventarioTema>(tema_);
    }

// Compara dos familias completas utilizando el mismo consumidor.
void demo_abstract_factory() {
    for (const auto& [nombre, tema] : std::vector<std::pair<std::string,std::string>>{
            {"Claro","CLARO"}, {"Oscuro","OSCURO"}}) {
        FamiliaTema familia(tema);
        std::cout << nombre << ": " << familia.marcador()->mostrar(5)
                  << " | " << familia.inventario()->mostrar("MP9") << '\n';
    }
}

} // namespace cs

// Salida esperada:
//   Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
//   Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
