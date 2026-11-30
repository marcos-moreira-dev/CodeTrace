// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c pila.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#ifndef CODETRACE_PILA_H
#define CODETRACE_PILA_H

#include <stddef.h>

/* Pila de enteros con capacidad explícita y almacenamiento propio. */
typedef struct Pila Pila;
// Crea una pila cuyo almacenamiento debe liberarse con pila_destruir.
Pila *pila_crear(size_t capacidad);
// Añade un elemento si queda espacio.
int pila_insertar(Pila *pila, int valor);
// Devuelve la cima mediante el parámetro de salida y señala si existía.
int pila_extraer(Pila *pila, int *valor);
// Libera la pila y los recursos que posee.
void pila_destruir(Pila *pila);

#endif

// Salida esperada:
//   20
//   10
