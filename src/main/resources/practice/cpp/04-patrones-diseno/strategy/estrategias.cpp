// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp estrategias.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "estrategia.hpp"
// Estrategia concreta que conserva el subtotal.
class Normal final : public Estrategia {
public: double total(double x) const override { return x; }
};
// Estrategia concreta que aplica una reducción del 15 %.
class Descuento final : public Estrategia {
public: double total(double x) const override { return x * 0.85; }
};
// Oculta la construcción de la política normal.
std::unique_ptr<Estrategia> normal() { return std::make_unique<Normal>(); }
// Oculta la construcción de la política de descuento.
std::unique_ptr<Estrategia> descuento() { return std::make_unique<Descuento>(); }

// Salida esperada:
//   100
//   85
