// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe factory
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — mensajes del chat de equipo.
// Patrón: Simple Factory.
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

// Contrato común del producto que consume el cliente.
struct MensajeSala {
    virtual ~MensajeSala() = default;
    virtual std::string mostrar() const = 0;
};
// Producto concreto que conserva el contenido del aviso.
class MensajeChat final : public MensajeSala {
    std::string contenido_;
public:
    explicit MensajeChat(std::string contenido) : contenido_(std::move(contenido)) {}
    std::string mostrar() const override;
};
// Fábrica simple que entrega propiedad exclusiva sobre un mensaje.
std::unique_ptr<MensajeSala> crear_aviso(std::string texto);
void demo_factory();

} // namespace cs

// Salida esperada:
//   Chat de equipo: Ronda iniciada
