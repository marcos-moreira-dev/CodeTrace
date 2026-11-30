// Cada iteración inserta el siguiente elemento en el prefijo ya ordenado.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
// Ordena un arreglo ampliando el prefijo ordenado; después imprime la secuencia resultante.
int main(void) {
    int v[] = {5, 2, 4, 1};
    for (size_t i = 1; i < 4; ++i) {
        int x = v[i]; size_t j = i;
        // Desplaza únicamente claves mayores, preservando el orden relativo de los elementos iguales.
        while (j && v[j-1] > x) { v[j] = v[j-1]; --j; }
        v[j] = x;
    }
    for (size_t i = 0; i < 4; ++i) printf("%d\n", v[i]);
    return 0;
}

// Salida esperada:
// 1
// 2
// 4
// 5
