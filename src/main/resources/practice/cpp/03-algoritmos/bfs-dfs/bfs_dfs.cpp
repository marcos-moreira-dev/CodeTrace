// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra bfs_dfs.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <deque>
#include <iostream>
#include <map>
#include <set>
#include <stack>
#include <string>
#include <vector>

/**
 * Cliente de recorridos BFS y DFS sobre listas de adyacencia.
 *
 * BFS usa una cola para recorrer niveles desde el origen.
 * DFS usa una pila y profundiza antes de retroceder. Ambas
 * técnicas visitan O(V+E) relaciones bajo una lista de
 * adyacencias y guardan hasta O(V) vértices auxiliares.
 */
using Grafo = std::map<std::string, std::vector<std::string>>;
// Explora por niveles mediante una cola FIFO y marca cada vértice al descubrirlo.
void bfs(const Grafo& g, const std::string& inicio) {
    std::deque<std::string> cola{inicio};
    std::set<std::string> visto{inicio};
    while (!cola.empty()) {
        auto v = cola.front(); cola.pop_front();
        std::cout << v << ' ';
        for (const auto& w : g.at(v)) if (visto.insert(w).second) cola.push_back(w);
    }
}
// Profundiza usando una pila explícita y descarta vértices ya procesados.
void dfs(const Grafo& g, const std::string& inicio) {
    std::stack<std::string> pila;
    std::set<std::string> visto;
    pila.push(inicio);
    while (!pila.empty()) {
        auto v = pila.top(); pila.pop();
        if (!visto.insert(v).second) continue;
        std::cout << v << ' ';
        const auto& vecinos = g.at(v);
        // Apila los vecinos en orden inverso para visitar primero el que figura al inicio de la lista.
        for (auto it = vecinos.rbegin(); it != vecinos.rend(); ++it)
            if (!visto.contains(*it)) pila.push(*it);
    }
}
// Contrasta los órdenes de recorrido de un mismo grafo dirigido.
int main() {
    Grafo g{{"A", {"B", "C"}}, {"B", {"D"}}, {"C", {"E"}}, {"D", {}}, {"E", {}}};
    std::cout << "BFS: "; bfs(g, "A");
    std::cout << "\nDFS: "; dfs(g, "A");
    std::cout << '\n';
}

// Salida esperada:
//   BFS: A B C D E 
//   DFS: A B D C E
