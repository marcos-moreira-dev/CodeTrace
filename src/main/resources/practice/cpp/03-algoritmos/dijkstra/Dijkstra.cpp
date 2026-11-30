// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra Dijkstra.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#include <functional>
#include <iostream>
#include <limits>
#include <queue>
#include <stdexcept>
#include <utility>
#include <vector>

using Arista = std::pair<int, int>; // destino y peso
// Calcula distancias mínimas desde un origen con pesos no negativos y costos representables por int.
std::vector<int> dijkstra(const std::vector<std::vector<Arista>>& grafo, int inicio) {
    const int infinito = std::numeric_limits<int>::max();
    std::vector<int> distancia(grafo.size(), infinito);
    using Estado = std::pair<int, int>; // distancia y nodo
    // Prioriza el estado con menor distancia acumulada.
    std::priority_queue<Estado, std::vector<Estado>, std::greater<>> cola;
    distancia[inicio] = 0;
    cola.push({0, inicio});
    while (!cola.empty()) {
        auto [costo, nodo] = cola.top();
        cola.pop();
        // Descarta entradas obsoletas que permanecieron en la cola después de una mejora.
        if (costo != distancia[nodo]) continue;
        for (auto [destino, peso] : grafo[nodo]) {
            if (peso < 0) throw std::invalid_argument("Peso negativo");
            // Relaja la arista únicamente si la suma es representable y reduce la distancia conocida.
            if (costo <= infinito - peso && costo + peso < distancia[destino]) {
                distancia[destino] = costo + peso;
                cola.push({distancia[destino], destino});
            }
        }
    }
    return distancia;
}
// Comprueba que un camino indirecto puede costar menos que el directo.
int main() {
    std::vector<std::vector<Arista>> grafo = {{{1, 2}, {2, 8}}, {{2, 3}}, {}};
    for (int valor : dijkstra(grafo, 0)) std::cout << valor << ' ';
    std::cout << '\n';
}

// Salida esperada:
//   0 2 5
