// string_view observa una secuencia sin poseerla; el texto original debe seguir vivo.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <string>
#include <string_view>
int main() {
    std::string texto = "biblioteca";
    std::string_view vista = texto;
    vista.remove_prefix(5);
    std::cout << vista << '\n';
}

// Salida esperada:
// oteca
