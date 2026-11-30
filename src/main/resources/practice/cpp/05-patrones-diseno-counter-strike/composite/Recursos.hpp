// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe composite
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — árbol de mapas de Counter-Strike.
// Patrón: Composite.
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

// Abstracción común para contar hojas o subárboles.
struct Recurso {
    virtual ~Recurso() = default;
    virtual int contar() const = 0;
};
// Hoja que representa un recurso individual de mapa.
class ArchivoMapa final : public Recurso {
    std::string nombre_;
public:
    explicit ArchivoMapa(std::string nombre) : nombre_(std::move(nombre)) {}
    int contar() const override;
};
// Compuesto propietario de una colección de recursos heterogéneos.
class CarpetaMapa final : public Recurso {
    std::vector<std::unique_ptr<Recurso>> hijos_;
public:
    void agregar(std::unique_ptr<Recurso> hijo);
    int contar() const override;
};
void demo_composite();

} // namespace cs

// Salida esperada:
//   Mapas registrados: 3
