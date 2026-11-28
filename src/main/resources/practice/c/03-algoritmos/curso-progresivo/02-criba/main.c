// Marcar los múltiplos desde p*p evita repetir los que ya procesaron primos menores.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    bool compuesto[16] = {false};
    for (int p = 2; p * p <= 15; ++p)
        if (!compuesto[p]) for (int m = p*p; m <= 15; m += p) compuesto[m] = true;
    for (int p = 2; p <= 15; ++p) if (!compuesto[p]) printf("%d\n", p);
    return 0;
}

// Salida esperada:
// 2
// 3
// 5
// 7
// 11
// 13
