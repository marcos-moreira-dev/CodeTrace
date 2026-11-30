// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe builder
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — configurar una sala de rescate en cs_office.
// Patrón: Builder.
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

// Producto que reúne las opciones de una sesión ficticia.
struct Sala { std::string mapa; int rondas; bool rehenes; };
// Builder que acumula cambios sobre una configuración pendiente.
class Configurador {
    Sala sala_{"de_dust2", 6, false};
public:
    Configurador& mapa(std::string nombre);
    Configurador& rondas(int n);
    Configurador& rescate(bool valor);
    Sala construir() const;
};
void demo_builder();

} // namespace cs

// Salida esperada:
//   Sala: cs_office, rondas=12, rehenes=true
