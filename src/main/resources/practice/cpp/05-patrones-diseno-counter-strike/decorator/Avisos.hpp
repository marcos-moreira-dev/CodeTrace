// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe decorator
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — etiquetas de ronda y urgencia de un aviso.
// Patrón: Decorator.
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

// Contrato funcional que permite tratar avisos originales y decorados de la misma manera.
using AvisoEquipo = std::function<std::string()>;
// Devuelve un nuevo aviso que añade prioridad visual.
AvisoEquipo urgente(AvisoEquipo aviso);
// Devuelve un nuevo aviso que incorpora una etiqueta de ronda.
AvisoEquipo de_ronda(AvisoEquipo aviso, int ronda);
void demo_decorator();

} // namespace cs

// Salida esperada:
//   [RONDA 12] [URGENTE] Rehén virtual rescatado
