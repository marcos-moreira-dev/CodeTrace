// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe adapter
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — ping = latencia de la conexión al servidor.
// Patrón: Adapter.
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

// Proveedor existente que expone una medición ficticia en microsegundos.
struct TelemetriaLegada {
    int microsegundos() const { return 42000; }
};
// Intermediario que ofrece la representación de latencia requerida por el consumidor.
class AdaptadorPing {
    const TelemetriaLegada& origen_;
public:
    explicit AdaptadorPing(const TelemetriaLegada& origen) : origen_(origen) {}
    // La referencia no posee el servidor: debe vivir más que este adaptador.
    std::string mostrar() const;
};
void demo_adapter();

} // namespace cs

// Salida esperada:
//   Ping: 42 ms
