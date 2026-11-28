// La lista posee sus nodos; ambos extremos son NULL cuando está vacía.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
typedef struct Nodo { int valor; struct Nodo *prev, *sig; } Nodo;
typedef struct { Nodo *primero, *ultimo; size_t n; } Lista;
bool agregar(Lista *l, int valor);
bool extraer(Lista *l, int *valor);
bool eliminar(Lista *l, int valor);
void destruir(Lista *l);
#endif
