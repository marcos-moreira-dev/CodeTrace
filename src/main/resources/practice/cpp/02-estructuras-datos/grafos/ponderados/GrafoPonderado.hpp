// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra main.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#pragma once
#include <cmath>
#include <string>
#include <stdexcept>
#include <unordered_map>
#include <vector>

/**
 * Grafo dirigido y ponderado con adyacencias; memoria O(V+E).
 * La estructura permite pesos negativos pero Dijkstra NO; elegir
 * algoritmo corresponde al cliente de algoritmos, no al modelo.
 */
// Representa una conexión saliente y su costo.
struct Arista{
    std::string destino;
    double peso;
};
class GrafoPonderado{
    std::unordered_map<std::string,std::vector<Arista>> ady;
public:
    // Añade una arista dirigida de peso finito y registra el destino incluso si carece de salidas.
    void conectar(std::string origen,std::string destino,double peso){
        if(!std::isfinite(peso))throw std::invalid_argument("Peso");
        ady[origen].push_back({destino,peso});
        ady.try_emplace(destino);
    }
    // Expone las aristas salientes de un vértice existente como referencia de solo lectura.
    const std::vector<Arista>& vecinos(const std::string& origen)const{
        return ady.at(origen);
    }
};

// Salida esperada:
//   Arcos desde GYE: 2
