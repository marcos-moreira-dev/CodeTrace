// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe builder
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — configurar una sala de rescate en cs_office.
// Patrón: Builder.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Sala.hpp"

namespace cs {

// Selecciona el escenario de la configuración pendiente.
Configurador& Configurador::mapa(std::string nombre) { sala_.mapa = std::move(nombre); return *this; }

// Establece el número de rondas previsto.
Configurador& Configurador::rondas(int n) { sala_.rondas = n; return *this; }

// Selecciona la modalidad virtual de la sala.
Configurador& Configurador::rescate(bool valor) { sala_.rehenes = valor; return *this; }

// Valida las opciones y entrega un producto independiente del estado mutable del constructor.
Sala Configurador::construir() const {
        // Devolvemos una copia: futuros cambios del builder no afectan a la sala.
        if (sala_.mapa.empty() || sala_.rondas <= 0) throw std::invalid_argument("Sala inválida");
        return sala_;
    }

// Construye una sala por etapas y presenta sus opciones finales.
void demo_builder() {
    auto s = Configurador().mapa("cs_office").rondas(12).rescate(true).construir();
    std::cout << "Sala: " << s.mapa << ", rondas=" << s.rondas
              << ", rehenes=" << (s.rehenes ? "true" : "false") << '\n';
}

} // namespace cs

// Salida esperada:
//   Sala: cs_office, rondas=12, rehenes=true
