// weak_ptr observa sin prolongar la vida del objeto; lock obtiene propiedad temporal.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
#include <memory>
int main() {
    std::weak_ptr<int> observador;
    {
        auto propietario = std::make_shared<int>(8);
        observador = propietario;
        if (auto vivo = observador.lock()) std::cout << *vivo << '\n';
    }
    std::cout << std::boolalpha << observador.expired() << '\n';
}

// Salida esperada:
// 8
// true
