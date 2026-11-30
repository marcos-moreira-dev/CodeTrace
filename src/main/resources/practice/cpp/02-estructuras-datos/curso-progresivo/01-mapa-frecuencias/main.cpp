// map mantiene las claves ordenadas; acceder a una clave nueva inicializa su contador.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <map>
#include <string>
// Acumula frecuencias por palabra y enumera los pares ordenados por clave.
int main() {
    std::map<std::string,int> cuenta;
    for (const std::string palabra : {"pan","leche","pan"}) ++cuenta[palabra];
    for (const auto& [p,n] : cuenta) std::cout << p << ' ' << n << '\n';
}

// Salida esperada:
// leche 1
// pan 2
