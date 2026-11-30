// Heap fijo: cada padre es mayor o igual que sus hijos.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
#define CAPACIDAD 5
typedef struct { int datos[CAPACIDAD]; size_t n; } Heap;
// Añade una prioridad si existe capacidad disponible.
bool insertar(Heap *h, int valor);
// Retira la prioridad máxima si existe algún elemento.
bool extraer(Heap *h, int *valor);
#endif
