// Una referencia const permite leer un objeto sin copiarlo ni modificarlo.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <string>
void mostrar(const std::string& texto) { std::cout << texto << '\n'; }
int main() { mostrar("Biblioteca"); }

// Salida esperada:
// Biblioteca
