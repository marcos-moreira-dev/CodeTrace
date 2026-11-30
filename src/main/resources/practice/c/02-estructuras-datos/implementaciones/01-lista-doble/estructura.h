// La lista posee sus nodos; ambos extremos son NULL cuando está vacía.
#ifndef ESTRUCTURA_H
#define ESTRUCTURA_H
#include <stdbool.h>
#include <stddef.h>
typedef struct Nodo { int valor; struct Nodo *prev, *sig; } Nodo;
typedef struct { Nodo *primero, *ultimo; size_t n; } Lista;
// Anexa al final; informa si la reserva de memoria tuvo éxito.
bool agregar(Lista *l, int valor);
// Extrae la cabeza y escribe su valor si existe.
bool extraer(Lista *l, int *valor);
// Retira la primera coincidencia de valor.
bool eliminar(Lista *l, int valor);
// Libera el almacenamiento de todos los nodos.
void destruir(Lista *l);
#endif
