// El acumulador conserva la suma parcial después de cada iteración.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int suma = 0;
    for (int i = 1; i <= 5; ++i) suma += i;
    printf("%d\n", suma);
    return 0;
}

// Salida esperada:
// 15
