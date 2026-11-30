// Los flujos cierran el archivo al salir de su alcance; comprueba el estado antes de usar los datos.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <fstream>
#include <iostream>
#include <string>
int main() {
    { std::ofstream f("datos.txt"); f << "pan\n"; if (!f) return 1; }
    std::ifstream f("datos.txt"); std::string linea;
    if (!std::getline(f,linea)) return 1;
    std::cout << linea << '\n';
}

// Salida esperada:
// pan
