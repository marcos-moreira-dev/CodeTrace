// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c pila.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include "pila.h"
#include <stdint.h>
#include <stdlib.h>

// Representación privada: almacenamiento propio, capacidad fija y ocupación lógica.
struct Pila {
    int *datos;
    size_t cantidad;
    size_t capacidad;
};

// Reserva el descriptor y sus datos, comprobando desbordamiento y fallos de asignación.
Pila *pila_crear(size_t capacidad) {
    if (capacidad == 0 || capacidad > SIZE_MAX / sizeof(int)) return NULL;
    Pila *pila = malloc(sizeof *pila);
    if (!pila) return NULL;
    pila->datos = malloc(capacidad * sizeof(int));
    if (!pila->datos) { free(pila); return NULL; }
    pila->cantidad = 0;
    pila->capacidad = capacidad;
    return pila;
}
// Inserta en la cima sin superar la capacidad.
int pila_insertar(Pila *pila, int valor) {
    if (!pila || pila->cantidad == pila->capacidad) return 0;
    pila->datos[pila->cantidad++] = valor;
    return 1;
}
// Retira la cima y escribe su valor únicamente si la operación es válida.
int pila_extraer(Pila *pila, int *valor) {
    if (!pila || !valor || !pila->cantidad) return 0;
    *valor = pila->datos[--pila->cantidad];
    return 1;
}
// Libera primero el arreglo poseído y luego el descriptor.
void pila_destruir(Pila *pila) {
    if (!pila) return;
    free(pila->datos);
    free(pila);
}

// Salida esperada:
//   20
//   10
