// CodeTrace | Referencia: C++20 / g++ 13+
// Compilar: g++ -std=c++20 -Wall -Wextra Observer.cpp -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <functional>
#include <iostream>
#include <vector>
// Publicador que conserva callbacks en lugar de referencias a objetos de una jerarquía.
class Emisor {
    std::vector<std::function<void(int)>> oyentes;
public:
    // Registra una reacción invocable para futuras notificaciones.
    void suscribir(std::function<void(int)> escucha) { oyentes.push_back(escucha); }
    // Notifica a todos los callbacks registrados con el valor publicado.
    void actualizar(int valor) {
        for (const auto& escucha : oyentes) escucha(valor);
    }
};
// Conecta una reacción de consola y comprueba la publicación de un valor.
int main() {
    Emisor emisor;
    emisor.suscribir([](int n) { std::cout << "Nuevo valor: " << n << '\n'; });
    emisor.actualizar(42);
    return 0;
}

// Salida esperada:
//   Nuevo valor: 42
