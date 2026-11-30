// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe abstract-factory
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — HUD de marcador e inventario con temas compatibles.
// Patrón: Abstract Factory.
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

// Contrato del producto que presenta la puntuación.
struct EtiquetaMarcador {
    virtual ~EtiquetaMarcador() = default;
    virtual std::string mostrar(int p) const = 0;
};
// Contrato del producto que presenta los datos del inventario.
struct EtiquetaInventario {
    virtual ~EtiquetaInventario() = default;
    virtual std::string mostrar(const std::string& item) const = 0;
};
// Producto concreto parametrizado por el estilo visual.
class MarcadorTema final : public EtiquetaMarcador {
    std::string tema_;
public:
    explicit MarcadorTema(std::string tema) : tema_(std::move(tema)) {}
    std::string mostrar(int p) const override;
};
// Segundo producto concreto de la familia visual.
class InventarioTema final : public EtiquetaInventario {
    std::string tema_;
public:
    explicit InventarioTema(std::string tema) : tema_(std::move(tema)) {}
    std::string mostrar(const std::string& item) const override;
};
// Fábrica abstracta que agrupa la creación de productos compatibles.
struct FamiliaHud {
    virtual ~FamiliaHud() = default;
    virtual std::unique_ptr<EtiquetaMarcador> marcador() const = 0;
    virtual std::unique_ptr<EtiquetaInventario> inventario() const = 0;
};
// Fábrica concreta que conserva un tema común para ambos productos.
class FamiliaTema final : public FamiliaHud {
    std::string tema_;
public:
    explicit FamiliaTema(std::string tema) : tema_(std::move(tema)) {}
    // Cada puntero posee su producto: se destruye automáticamente (RAII).
    std::unique_ptr<EtiquetaMarcador> marcador() const override;
    std::unique_ptr<EtiquetaInventario> inventario() const override;
};
void demo_abstract_factory();

} // namespace cs

// Salida esperada:
//   Claro: [CLARO] CT=5 | [CLARO] equipo=MP9
//   Oscuro: [OSCURO] CT=5 | [OSCURO] equipo=MP9
