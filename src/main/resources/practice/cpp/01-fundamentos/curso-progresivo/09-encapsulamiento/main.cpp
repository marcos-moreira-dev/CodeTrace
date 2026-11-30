// El método mantiene el invariante del objeto; el llamador no modifica directamente el saldo.
// Compilar: g++ -std=c++23 main.cpp -o main.exe
// Ejecutar: main.exe

#include <iostream>
class Cuenta {
    int saldo = 0;
public:
    void depositar(int monto) { if (monto > 0) saldo += monto; }
    int consultar() const { return saldo; }
};
int main() {
    Cuenta cuenta; cuenta.depositar(20); cuenta.depositar(-3);
    std::cout << cuenta.consultar() << '\n';
}

// Salida esperada:
// 20
