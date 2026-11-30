// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe template-method
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — resumen de una ronda virtual en dos formatos.
// Patrón: Template Method.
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

// Abstracción que define la plantilla no virtual y sus pasos variables.
class Reporte {
public:
    virtual ~Reporte() = default;
    std::string generar(const std::string& mapa, int puntos) const;
protected:
    // Punto de extensión para el encabezado.
    virtual std::string encabezado(const std::string&) const = 0;
    // Punto de extensión para representar el dato.
    virtual std::string detalle(int) const = 0;
};
// Variante concreta de presentación textual.
class ReporteTexto final : public Reporte {
    std::string encabezado(const std::string& mapa) const override;
    std::string detalle(int p) const override;
};
// Variante concreta de presentación tabular.
class ReporteCsv final : public Reporte {
    std::string encabezado(const std::string& mapa) const override;
    std::string detalle(int p) const override;
};
void demo_template();

} // namespace cs

// Salida esperada:
//   Texto: Partida de_dust2: CT=7
//   CSV: mapa,rondasCt;de_dust2,7
