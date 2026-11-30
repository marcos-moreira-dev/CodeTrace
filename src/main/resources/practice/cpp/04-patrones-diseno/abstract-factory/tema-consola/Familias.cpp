// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Familias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Familias.hpp"
#include <memory>
#include <string>
#include <utility>

namespace {
// Producto concreto que representa el botón mediante texto.
struct BotonTexto final:Boton {
    std::string texto;
    explicit BotonTexto(std::string t):texto(std::move(t)){}
    std::string pintar()const override{return texto;}
};
// Producto concreto que representa un diálogo mediante texto.
struct DialogoTexto final:Dialogo {
    std::string texto;
    explicit DialogoTexto(std::string t):texto(std::move(t)){}
    std::string pintar()const override{return texto;}
};
// Fábrica concreta que crea dos productos compatibles de la familia clara.
struct Claro final:Fabrica {
    std::unique_ptr<Boton> boton()const override{
        return std::make_unique<BotonTexto>("[ OK ]");
    }
    std::unique_ptr<Dialogo> dialogo()const override{
        return std::make_unique<DialogoTexto>("Ventana clara");
    }
};
// Fábrica concreta que mantiene la coherencia de la familia oscura.
struct Oscuro final:Fabrica {
    std::unique_ptr<Boton> boton()const override{
        return std::make_unique<BotonTexto>("< OK >");
    }
    std::unique_ptr<Dialogo> dialogo()const override{
        return std::make_unique<DialogoTexto>("Ventana oscura");
    }
};
}
// Entrega al cliente una fábrica clara mediante su contrato y propiedad exclusiva.
std::unique_ptr<Fabrica> fabricaClara(){return std::make_unique<Claro>();}
// Entrega la variante oscura sin exponer su clase concreta.
std::unique_ptr<Fabrica> fabricaOscura(){return std::make_unique<Oscuro>();}

// Salida esperada:
//   [ OK ] / Ventana clara
//   < OK > / Ventana oscura
