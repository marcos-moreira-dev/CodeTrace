// Una suma prefija permite calcular la suma de un intervalo mediante dos consultas.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <array>
#include <iostream>
// Construye sumas acumuladas y obtiene la suma del intervalo semiabierto [1,3).
int main() {
    std::array<int,4> datos{3,5,7,9};
    std::array<int,5> prefijo{};
    // Cada prefijo almacena la suma de los primeros i+1 elementos.
    for (std::size_t i=0;i<datos.size();++i) prefijo[i+1]=prefijo[i]+datos[i];
    std::cout << prefijo[3]-prefijo[1] << '\n';
}

// Salida esperada:
// 12
