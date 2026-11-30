// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe command
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — registro reversible de una ronda CT.
// Patrón: Command.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Cabecera: declara la interfaz; las operaciones principales se definen en el .cpp.
#pragma once
#include <iostream>
#include <string>
#include <vector>
#include <memory>
#include <functional>
#include <utility>
#include <stdexcept>
namespace cs {

// Receptor que conserva los contadores de resultados de la partida ficticia.
struct Marcador { int ct = 0, t = 0; };
// Contrato de una petición ejecutable y reversible.
struct Comando {
    virtual ~Comando() = default;
    virtual void ejecutar() = 0;
    virtual void deshacer() = 0;
};
// Comando concreto que mantiene una referencia al receptor y su estado de ejecución.
class SumarCt final : public Comando {
    Marcador& receptor_;
    bool ejecutado_ = false;
public:
    explicit SumarCt(Marcador& receptor) : receptor_(receptor) {}
    void ejecutar() override;
    void deshacer() override;
};
void demo_command();

} // namespace cs

// Salida esperada:
//   Tras ejecutar: CT=1
//   Tras deshacer: CT=0
