// CodeTrace | Referencia: C++23
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "nota.hpp"
#include <iostream>
// Actúa como cuidador: conserva una instantánea y la devuelve al originador para recuperar el estado anterior.
int main() {
    Nota nota;
    nota.escribir("Comprar pan");
    const auto copia = nota.guardar();
    nota.escribir("Comprar leche");
    nota.restaurar(copia);
    std::cout << nota.leer() << '\n';
}

// Salida esperada:
// Comprar pan
