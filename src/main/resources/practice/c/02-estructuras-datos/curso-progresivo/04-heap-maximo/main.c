// En un heap máximo el padre no es menor que sus hijos; subir restaura el invariante tras insertar.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
// Inserta en un arreglo con capacidad suficiente y desplaza padres menores hasta encontrar el hueco correcto.
static void insertar(int *h, size_t *n, int x) {
    size_t i = (*n)++;
    while (i > 0 && h[(i-1)/2] < x) {
        h[i] = h[(i-1)/2]; i = (i-1)/2;
    }
    h[i] = x;
}
// Comprueba que el máximo permanece en la raíz después de tres inserciones.
int main(void) {
    int heap[5]; size_t n = 0;
    insertar(heap, &n, 4); insertar(heap, &n, 9); insertar(heap, &n, 7);
    printf("%d\n", heap[0]);
    return 0;
}

// Salida esperada:
// 9
