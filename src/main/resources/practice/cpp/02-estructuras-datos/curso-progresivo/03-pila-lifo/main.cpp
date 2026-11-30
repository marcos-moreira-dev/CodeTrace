// La pila permite consultar y retirar únicamente el último elemento insertado.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <stack>
// Simula un historial donde se deshace primero la última acción registrada.
int main() {
    std::stack<int> historial;
    historial.push(2); historial.push(7);
    while (!historial.empty()) { std::cout << historial.top() << '\n'; historial.pop(); }
}

// Salida esperada:
// 7
// 2
