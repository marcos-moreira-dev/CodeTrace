// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe strategy
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — eco = fase de ahorro de créditos virtuales.
// Patrón: Strategy.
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

// Política concreta que representa el ahorro de créditos.
std::string eco(int p);
// Política alternativa que representa una asignación de créditos.
std::string equipo(int p);
// Contexto que conserva la estrategia funcional seleccionada.
class Economia {
    std::function<std::string(int)> politica_;
public:
    // Inicializa el contexto con una política proporcionada por el cliente.
    explicit Economia(std::function<std::string(int)> politica) : politica_(std::move(politica)) {}
    // Reemplaza la política conservada por el contexto.
    void cambiar(std::function<std::string(int)> politica);
    // Ejecuta la política activa sin modificar el saldo recibido.
    std::string plan(int creditos) const;
};
// Demuestra el cambio de política durante la ejecución.
void demo_strategy();

} // namespace cs

// Salida esperada:
//   Eco: guardar 1500 créditos
//   Equipo: asignar 1500 créditos virtuales
