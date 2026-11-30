// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Exportadores.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Exportadores.hpp"
#include <memory>

namespace {
// Producto concreto que implementa el formato textual.
class ExportadorTexto final : public Exportador {
public:
    // Materializa la representación de texto del documento.
    std::string exportar(const std::string& d) const override {
        return "TXT: " + d;
    }
};
}

// Ejecuta el flujo común utilizando el contrato del producto creado por la subclase.
std::string Creador::preparar(const std::string& d) const {
    auto producto = crear();
    return producto->exportar(d);
}
// Selecciona y entrega el producto concreto mediante propiedad exclusiva.
std::unique_ptr<Exportador> CreadorTexto::crear() const {
    return std::make_unique<ExportadorTexto>();
}

// Salida esperada:
//   TXT: Factura 001
