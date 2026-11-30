// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra cuatro_reinas.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <cmath>
#include <iostream>
#include <vector>

/**
 * Cliente de backtracking: cuatro reinas sin conflictos.
 *
 * Para cada fila se elige columna y se descartan las que estén
 * atacadas por reinas previas. Si la rama es válida se recurre.
 * El árbol de búsqueda es combinatorio; la poda mejora casos,
 * pero no convierte el problema general en uno de tiempo lineal.
 */
// Explora las columnas de la siguiente fila, conservando solo configuraciones parciales compatibles.
void resolver(int fila, std::vector<int>& columnas, int& soluciones) {
    // Al completar todas las filas se ha encontrado una solución válida.
    if (fila == static_cast<int>(columnas.size())) {
        ++soluciones;
        for (int c : columnas) std::cout << c << ' ';
        std::cout << '\n';
        return;
    }
    for (int col = 0; col < static_cast<int>(columnas.size()); col++) {
        bool valida = true;
        // Descarta posiciones que comparten columna o diagonal con una reina anterior.
        for (int f = 0; f < fila; f++)
            if (columnas[f] == col || std::abs(columnas[f] - col) == fila - f)
                valida = false;
        if (valida) { columnas[fila] = col; resolver(fila + 1, columnas, soluciones); }
    }
}
// Enumera las soluciones para un tablero de cuatro filas.
int main() {
    std::vector<int> columnas(4);
    int soluciones = 0;
    resolver(0, columnas, soluciones);
    std::cout << "Soluciones: " << soluciones << '\n';
}

// Salida esperada:
//   1 3 0 2 
//   2 0 3 1 
//   Soluciones: 2
