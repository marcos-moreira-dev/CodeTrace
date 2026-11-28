// Un puntero permite modificar el objeto original mediante desreferenciación.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
static void intercambiar(int *a, int *b) {
    int temporal = *a;
    *a = *b;
    *b = temporal;
}
int main(void) {
    int a = 2, b = 9;
    intercambiar(&a, &b);
    printf("%d %d\n", a, b);
    return 0;
}

// Salida esperada:
// 9 2
