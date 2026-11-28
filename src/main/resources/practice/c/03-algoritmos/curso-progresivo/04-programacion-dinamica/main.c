// Guardar los dos resultados anteriores evita recalcular la recurrencia de Fibonacci.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    unsigned a = 0, b = 1;
    for (int i = 0; i < 8; ++i) { unsigned sig = a + b; a = b; b = sig; }
    printf("%u\n", a);
    return 0;
}

// Salida esperada:
// 21
