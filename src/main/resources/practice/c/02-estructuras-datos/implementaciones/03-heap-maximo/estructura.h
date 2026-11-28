// Heap fijo: cada padre es mayor o igual que sus hijos.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
#define CAPACIDAD 5
typedef struct { int datos[CAPACIDAD]; size_t n; } Heap;
bool insertar(Heap *h, int valor);
bool extraer(Heap *h, int *valor);
#endif
