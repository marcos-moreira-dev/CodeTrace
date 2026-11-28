// const impide modificar los elementos a través del parámetro; la longitud debe viajar aparte.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
static int sumar(const int *datos, size_t n) {
    int total = 0;
    for (size_t i = 0; i < n; ++i) total += datos[i];
    return total;
}
int main(void) {
    int datos[] = {2, 4, 6};
    printf("%d\n", sumar(datos, 3));
    return 0;
}

// Salida esperada:
// 12
