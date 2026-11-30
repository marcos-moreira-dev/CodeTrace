// La cola extrae los elementos en el mismo orden en que llegaron.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <queue>
// Simula una fila de turnos que se atiende por orden de llegada.
int main() {
    std::queue<int> turnos;
    turnos.push(3); turnos.push(8);
    while (!turnos.empty()) { std::cout << turnos.front() << '\n'; turnos.pop(); }
}

// Salida esperada:
// 3
// 8
