// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra tabla_hash.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.

#include <stdio.h>
#include <string.h>

/**
 * Cliente de una tabla hash mínima con sondeo lineal.
 *
 * Las claves son cadenas cortas. Dos claves con el mismo índice inicial
 * se almacenan en posiciones consecutivas libres. El factor de carga
 * se mantiene bajo para ofrecer O(1) promedio, pero el peor caso
 * de búsqueda e inserción es O(capacidad). No soporta borrado.
 */
enum { CAP = 11, MAX_CLAVE = 20 };
typedef struct { char clave[MAX_CLAVE]; int valor; int ocupado; } Celda;
typedef struct { Celda celdas[CAP]; } Tabla;

// Transforma una cadena en un índice inicial mediante una mezcla incremental de sus bytes.
static unsigned hash(const char *s) {
    unsigned h = 2166136261u;
    while (*s) { h ^= (unsigned char)*s++; h *= 16777619u; }
    return h % CAP;
}
// Inserta o actualiza una clave mediante sondeo lineal; rechaza claves demasiado largas o una tabla llena.
static int poner(Tabla *t, const char *s, int valor) {
    if (strlen(s) >= MAX_CLAVE) return 0;
    unsigned indice = hash(s);
    for (unsigned n = 0; n < CAP; n++) {
        Celda *c = &t->celdas[(indice + n) % CAP];
        if (!c->ocupado || strcmp(c->clave, s) == 0) {
            if (!c->ocupado) { strcpy(c->clave, s); c->ocupado = 1; }
            c->valor = valor;
            return 1;
        }
    }
    return 0;
}
// Repite el sondeo y termina al hallar la clave o una celda nunca ocupada.
static int obtener(const Tabla *t, const char *s, int *salida) {
    unsigned indice = hash(s);
    for (unsigned n = 0; n < CAP; n++) {
        const Celda *c = &t->celdas[(indice + n) % CAP];
        if (!c->ocupado) return 0;
        if (strcmp(c->clave, s) == 0) { *salida = c->valor; return 1; }
    }
    return 0;
}
// Inserta dos asociaciones y recupera el valor de una clave conocida.
int main(void) {
    Tabla tabla = {0};
    int resultado;
    poner(&tabla, "sensor", 42);
    poner(&tabla, "router", 7);
    if (obtener(&tabla, "sensor", &resultado))
        printf("sensor=%d\n", resultado);
    return 0;
}

// Salida esperada:
//   sensor=42
