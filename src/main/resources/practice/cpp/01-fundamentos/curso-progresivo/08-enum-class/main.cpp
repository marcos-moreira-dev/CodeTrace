// enum class limita los nombres al tipo y no convierte implícitamente sus valores a enteros.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
enum class Estado { pendiente, listo };
int main() {
    Estado pedido = Estado::listo;
    std::cout << (pedido == Estado::listo ? "Listo" : "Pendiente") << '\n';
}

// Salida esperada:
// Listo
