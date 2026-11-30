// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp Exportadores.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "Exportadores.hpp"
#include <iostream>
#include <memory>
#include <stdexcept>

/**
 * Cliente Factory Method en C++20 con interfaz, creador y producto.
 *
 * CreadorTexto decide qué Exportador devuelve a través del método
 * protegido crear(). El algoritmo preparar() no necesita conocerlo.
 * Las dependencias se transmiten por unique_ptr, con destrucción
 * determinista y sin fugas. Contrastar con una función fábrica
 * simple que no usa herencia entre creadores.
 */
// Selecciona un creador concreto y comprueba su resultado utilizando el contrato abstracto.
int main() {
    std::unique_ptr<Creador> creador = std::make_unique<CreadorTexto>();
    const auto salida = creador->preparar("Factura 001");
    std::cout << salida << '\n';
    if (salida != "TXT: Factura 001") throw std::logic_error("Fábrica");
}

// Salida esperada:
//   TXT: Factura 001
