// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra kahn.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <iostream>
#include <map>
#include <queue>
#include <stdexcept>
#include <string>
#include <vector>

/**
 * Cliente de orden topológico (Kahn) sobre un DAG.
 *
 * La arista A->B expresa dependencia: A debe finalizar antes que B.
 * El grado de entrada de B cuenta dependencias pendientes. Se atienden
 * primero vértices sin dependencias. Un ciclo deja vértices sin procesar:
 * se rechaza la ordenación, no se inventa un resultado parcial.
 *
 * O((V+E) log V) tiempo usando std::map (búsquedas logarítmicas),
 * y O(V+E) memoria. Con tablas hash el costo esperado se acerca a O(V+E).
 */
using Grafo = std::map<std::string, std::vector<std::string>>;

// Obtiene una secuencia compatible con las precedencias mediante los grados de entrada pendientes.
std::vector<std::string> ordenar(const Grafo& grafo) {
    std::map<std::string, int> entradas;
    for (const auto& [v, vecinos] : grafo) {
        entradas.try_emplace(v, 0);
        for (const auto& w : vecinos) entradas.try_emplace(w, 0);
    }
    for (const auto& [v, vecinos] : grafo)
        for (const auto& w : vecinos) entradas[w]++;
    // Conserva las tareas que ya pueden ejecutarse porque no tienen dependencias pendientes.
    std::queue<std::string> cola;
    for (const auto& [v, grado] : entradas)
        if (grado == 0) cola.push(v);
    std::vector<std::string> orden;
    while (!cola.empty()) {
        std::string v = cola.front(); cola.pop();
        orden.push_back(v);
        if (auto it = grafo.find(v); it != grafo.end())
            for (const auto& w : it->second)
                // Libera una dependencia y habilita el sucesor cuando se satisface la última.
                if (--entradas[w] == 0) cola.push(w);
    }
    // Detecta dependencias cíclicas si quedaron vértices sin procesar.
    if (orden.size() != entradas.size())
        throw std::logic_error("Dependencias cíclicas");
    return orden;
}
// Modela las precedencias de un flujo de construcción y muestra un orden válido.
int main() {
    Grafo g{
        {"Fuentes", {"Compilar"}},
        {"Compilar", {"Pruebas", "Empaquetar"}},
        {"Pruebas", {"Desplegar"}},
        {"Empaquetar", {"Desplegar"}},
        {"Desplegar", {}}
    };
    for (const auto& paso : ordenar(g)) std::cout << paso << '\n';
}

// Salida esperada:
//   Fuentes
//   Compilar
//   Pruebas
//   Empaquetar
//   Desplegar
