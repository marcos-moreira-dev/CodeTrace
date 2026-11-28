// Actualizar los dos enlaces conserva la posibilidad de recorrer la lista en ambos sentidos.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
typedef struct Nodo { int valor; struct Nodo *prev, *sig; } Nodo;
int main(void) {
    Nodo a = {1, NULL, NULL}, b = {2, &a, NULL}, c = {3, &b, NULL};
    a.sig = &b; b.sig = &c;
    for (Nodo *p = &c; p; p = p->prev) printf("%d\n", p->valor);
    return 0;
}

// Salida esperada:
// 3
// 2
// 1
