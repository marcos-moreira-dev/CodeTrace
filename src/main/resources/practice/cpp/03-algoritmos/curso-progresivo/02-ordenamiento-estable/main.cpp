// stable_sort conserva el orden relativo de elementos equivalentes según el comparador.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <algorithm>
#include <iostream>
#include <vector>
// Representa una clave de orden y una identidad para comprobar la estabilidad.
struct Pedido { int prioridad; char nombre; };
// Ordena por prioridad y verifica que A precede a C pese a tener la misma clave.
int main() {
    std::vector<Pedido> datos{{2,'A'},{1,'B'},{2,'C'}};
    std::stable_sort(datos.begin(), datos.end(), [](auto a, auto b){return a.prioridad<b.prioridad;});
    for (auto p : datos) std::cout << p.nombre << '\n';
}

// Salida esperada:
// B
// A
// C
