// La división entre enteros trunca el resultado; convertir antes de dividir conserva la fracción.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int total = 7, grupos = 2;
    printf("%d %d\n", total / grupos, total % grupos);
    printf("%.1f\n", (double)total / grupos);
    return 0;
}

// Salida esperada:
// 3 1
// 3.5
