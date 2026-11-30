// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe observer
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — notificar a los HUD de espectadores.
// Patrón: Observer.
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

// Sujeto que conserva las reacciones sin depender de pantallas concretas.
class MarcadorObservable {
    // Contrato funcional de los observadores.
    using Receptor = std::function<void(const std::string&, int)>;
    std::vector<Receptor> observadores_;
public:
    // Incorpora un callback que recibirá las siguientes publicaciones.
    void suscribir(Receptor receptor);
    // Publica equipo y puntos sin almacenar ni modificar el marcador.
    void anotar(const std::string& equipo, int puntos) const;
};
// Demuestra la notificación de dos resultados a un receptor.
void demo_observer();

} // namespace cs

// Salida esperada:
//   HUD: CT=2
//   HUD: T=1
