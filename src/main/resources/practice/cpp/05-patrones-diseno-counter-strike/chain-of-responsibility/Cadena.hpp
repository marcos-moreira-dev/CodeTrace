// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe chain-of-responsibility
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — avisos de rescate, minimapa e inventario virtual.
// Patrón: Chain of Responsibility.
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

// Solicitud que transporta una categoría y un detalle.
struct Aviso { std::string tipo, detalle; };
// Eslabón parametrizado por su categoría y propietario de su sucesor.
class Manejador {
    std::string tipo_, prefijo_;
    std::unique_ptr<Manejador> siguiente_;
public:
    Manejador(std::string tipo, std::string prefijo)
        : tipo_(std::move(tipo)), prefijo_(std::move(prefijo)) {}
    Manejador& enlazar(std::unique_ptr<Manejador> otro);
    std::string atender(const Aviso& aviso) const;
};
std::unique_ptr<Manejador> crear_cadena();
void demo_cadena();

} // namespace cs

// Salida esperada:
//   Rescate: rehén virtual liberado
//   Reconocimiento: rival marcado en el minimapa
//   Inventario: MP9 registrado como objeto virtual
//   Sin responsable: evento del servidor no reconocido
