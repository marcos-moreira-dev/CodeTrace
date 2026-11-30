// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra Pila.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#define CAPACIDAD 8
// El arreglo contiene los elementos activos entre cero y cantidad; la cima es el último índice ocupado.
typedef struct { int datos[CAPACIDAD]; int cantidad; } Pila;
// Anexa en la cima si existe capacidad libre.
int apilar(Pila *p, int valor) {
    if (p->cantidad == CAPACIDAD) return 0;
    p->datos[p->cantidad++] = valor; return 1;
}
// Retira el último elemento y reduce la ocupación.
int desapilar(Pila *p, int *resultado) {
    if (p->cantidad == 0) return 0;
    *resultado = p->datos[--p->cantidad]; return 1;
}
// Comprueba la disciplina LIFO con dos inserciones.
int main(void) {
    Pila p = { {0}, 0 };
    int valor = 0;
    apilar(&p, 12); apilar(&p, 8);
    if (desapilar(&p, &valor)) printf("%d\n", valor);
    return 0;
}

/*
 * Salida esperada:
 * 8
 */
