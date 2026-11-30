// std::string administra su memoria; substr devuelve una cadena independiente.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <string>
int main() {
    std::string texto = "panaderia";
    std::cout << texto.substr(0,3) << '\n';
}

// Salida esperada:
// pan
