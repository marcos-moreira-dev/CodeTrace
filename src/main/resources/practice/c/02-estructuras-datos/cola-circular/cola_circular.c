// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra cola_circular.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#include <stddef.h>

/**
 * Cliente de cola circular de capacidad fija.
 *
 * FIFO atiende elementos en orden de llegada. Cabeza y longitud
 * permiten reutilizar el mismo arreglo mediante aritmética modular.
 * Encolar y extraer cuestan O(1) y no desplazan el arreglo.
 * Las funciones devuelven un indicador de éxito para lleno/vacío.
 */
enum { CAPACIDAD = 4 };
typedef struct { int valores[CAPACIDAD]; size_t cabeza, n; } Cola;

// Inserta al final lógico mediante el índice circular, sin mover los elementos existentes.
static int encolar(Cola *c, int x) {
    if (c->n == CAPACIDAD) return 0;
    c->valores[(c->cabeza + c->n) % CAPACIDAD] = x;
    c->n++;
    return 1;
}
// Retira la cabeza FIFO y avanza el inicio lógico, liberando una posición.
static int extraer(Cola *c, int *salida) {
    if (!c->n || !salida) return 0;
    *salida = c->valores[c->cabeza];
    c->cabeza = (c->cabeza + 1) % CAPACIDAD;
    c->n--;
    return 1;
}
// Combina inserciones y extracciones para comprobar el orden de llegada.
int main(void) {
    Cola cola = {0};
    int x;
    encolar(&cola, 10);
    encolar(&cola, 20);
    extraer(&cola, &x);
    printf("%d\n", x);
    encolar(&cola, 30);
    while (extraer(&cola, &x)) printf("%d\n", x);
    return 0;
}

// Salida esperada:
//   10
//   20
//   30
