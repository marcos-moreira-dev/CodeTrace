// CodeTrace | Referencia: C++20
// Compilar: g++ -std=c++20 -Wall -Wextra abstract-factory/FamiliasHud.cpp adapter/Ping.cpp builder/Sala.cpp chain-of-responsibility/Cadena.cpp command/Comandos.cpp composite/Recursos.cpp decorator/Avisos.cpp facade/Fachada.cpp factory-method/Exportadores.cpp factory/Chat.cpp infraestructura/Controlador.cpp infraestructura/Modelo.cpp infraestructura/Vista.cpp main.cpp observer/MarcadorObservable.cpp strategy-puntuacion/Reglas.cpp strategy/Economia.cpp template-method/Reportes.cpp -o main.exe
// Ejecutar: main.exe template-method
// Desde una copia de la raíz de 05-patrones-diseno-counter-strike.
// Dominio: Counter-Strike — resumen de una ronda virtual en dos formatos.
// Patrón: Template Method.
// Glosario: CT/T = bandos; NPC = personaje no jugable; HUD = indicadores de pantalla.
// Implementación: enlazar este .cpp junto con main.cpp y los demás módulos.
#include "Reportes.hpp"

namespace cs {

// Fija el flujo de generación y delega la representación de sus partes.
std::string Reporte::generar(const std::string& mapa, int puntos) const {
        // El algoritmo fijo prepara el encabezado y después los datos.
        return encabezado(mapa) + detalle(puntos);
    }

// Representa el escenario en el encabezado textual.
std::string ReporteTexto::encabezado(const std::string& mapa) const { return "Partida " + mapa + ": "; }

// Representa la puntuación como texto legible.
std::string ReporteTexto::detalle(int p) const { return "CT=" + std::to_string(p); }

// Define las columnas y el primer dato del registro tabular.
std::string ReporteCsv::encabezado(const std::string& mapa) const { return "mapa,rondasCt;" + mapa + ","; }

// Completa el registro con la puntuación.
std::string ReporteCsv::detalle(int p) const { return std::to_string(p); }

// Compara las dos variantes mediante la misma operación de generación.
void demo_template() {
    std::cout << "Texto: " << ReporteTexto().generar("de_dust2", 7) << '\n';
    std::cout << "CSV: " << ReporteCsv().generar("de_dust2", 7) << '\n';
}

} // namespace cs

// Salida esperada:
//   Texto: Partida de_dust2: CT=7
//   CSV: mapa,rondasCt;de_dust2,7
