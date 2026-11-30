// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra mochila_01.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <algorithm>
#include <iostream>
#include <stdexcept>
#include <vector>

/**
 * Cliente de mochila 0/1 mediante una tabla compacta de DP.
 *
 * Los artículos no se repiten: la capacidad se recorre hacia
 * atrás en cada artículo. Con n artículos y capacidad C,
 * O(n*C) tiempo y O(C) memoria, seudopolinómico respecto a C.
 */
// Maximiza el valor de un subconjunto de artículos sin superar la capacidad.
int maximo(const std::vector<int>& peso, const std::vector<int>& valor, int C) {
    if (peso.size() != valor.size() || C < 0)
        throw std::invalid_argument("Entradas");
    // Cada celda representa el mejor valor alcanzable con esa capacidad.
    std::vector<int> dp(static_cast<size_t>(C) + 1);
    for (size_t i = 0; i < peso.size(); i++) {
        if (peso[i] <= 0 || valor[i] < 0) throw std::invalid_argument("Artículo");
        // Recorre capacidades de mayor a menor para que el artículo actual no pueda reutilizarse.
        for (int c = C; c >= peso[i]; --c)
            dp[c] = std::max(dp[c], dp[c - peso[i]] + valor[i]);
    }
    return dp[C];
}
// Comprueba el valor óptimo de un conjunto pequeño de artículos.
int main() {
    std::cout << maximo({2, 3, 4, 5}, {3, 4, 5, 8}, 8) << '\n';
}

// Salida esperada:
//   12
