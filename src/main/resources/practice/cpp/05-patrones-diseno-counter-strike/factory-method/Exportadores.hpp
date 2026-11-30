// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe factory-method
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — publicar puntuación CT como texto o CSV.
// Patrón: Factory Method.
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

// Producto funcional que transforma una puntuación en texto.
using Exportador = std::function<std::string(int)>;
// Creador abstracto que conserva el algoritmo común y permite variar el producto.
class CreadorReporte {
public:
    virtual ~CreadorReporte() = default;
    std::string publicar(int puntos) const;
protected:
    // Método fábrica que cada creador concreto implementa.
    virtual Exportador crear() const = 0;
};
// Creador que selecciona el exportador de texto.
class CreadorTexto final : public CreadorReporte {
    Exportador crear() const override;
};
// Creador que selecciona el exportador tabular.
class CreadorCsv final : public CreadorReporte {
    Exportador crear() const override;
};
void demo_factory_method();

} // namespace cs

// Salida esperada:
//   Texto: CT=7
//   CSV: equipo,rondas;CT,7
