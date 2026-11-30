// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe command
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — registro reversible de una ronda CT.
// Patrón: Command.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Comandos.hpp"

namespace cs {

// Aplica una vez la modificación del receptor y registra que puede revertirse.
void SumarCt::ejecutar() {
        if (ejecutado_) throw std::logic_error("Ya ejecutado");
        // La referencia conserva el marcador original, no una copia de los puntos.
        ++receptor_.ct; ejecutado_ = true;
    }

// Revierte el incremento previamente aplicado y habilita una ejecución posterior.
void SumarCt::deshacer() {
        if (!ejecutado_) throw std::logic_error("No ejecutado");
        --receptor_.ct; ejecutado_ = false;
    }

// Verifica la modificación y restauración del marcador mediante el mismo objeto comando.
void demo_command() {
    Marcador m;
    SumarCt comando(m);
    comando.ejecutar();
    std::cout << "Tras ejecutar: CT=" << m.ct << '\n';
    comando.deshacer();
    std::cout << "Tras deshacer: CT=" << m.ct << '\n';
}

} // namespace cs

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
