// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#include "CentroEventos.hpp"
#include <iostream>
// Observador concreto que presenta en consola los eventos recibidos.
struct Consola final : IObservador {
    // Representa el evento sin intervenir en el sujeto.
    void actualizar(const std::string& e) override { std::cout << e << '\n'; }
};
// Registra un observador cuya vida útil cubre la publicación y emite un evento de prueba.
int main() {
    CentroEventos centro;
    Consola pantalla;
    centro.registrar(pantalla);
    centro.publicar("Factura 001");
}

// Salida esperada:
//   Factura 001
