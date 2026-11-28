// En una lista circular el final enlaza con el inicio; recorrer hasta regresar al origen evita un bucle infinito.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
typedef struct Nodo { int valor; struct Nodo *sig; } Nodo;
int main(void) {
    Nodo a = {1, NULL}, b = {2, &a}, c = {3, &b};
    a.sig = &c;
    Nodo *p = &a;
    do { printf("%d\n", p->valor); p = p->sig; } while (p != &a);
    return 0;
}

// Salida esperada:
// 1
// 3
// 2
