// CodeTrace | Referencia: C17
// Compilar: gcc -std=c17 -Wall -Wextra -Wpedantic main.c padron.c -o main.exe
// Ejecutar: main.exe
// Medir: main.exe --medir
// Desde una copia de la carpeta del ejercicio.

#include "padron.h"
#include <stdlib.h>
#include <string.h>

static const char *const nombres[] = {
    "ANDRADE ANA", "AVILA PEDRO", "BENITEZ CARLOS", "CASTRO DANIEL",
    "GARCIA ANA", "GARCIA ANA", "GARCIA PEDRO", "MENDOZA LUIS",
    "MOREIRA JOSE", "PEREZ ELENA", "RODRIGUEZ MARIA", "ZAMBRANO PABLO"
};

// Compara sin restar claves: evita desbordamiento del tipo numérico.
static int comparar_id(const void *a, const void *b) {
    long long x = ((const Clave *)a)->id, y = ((const Clave *)b)->id;
    return (x > y) - (x < y);
}

// Codifica dos letras ASCII en 676 regiones; -1 indica un prefijo no admitido.
static int prefijo(const char *nombre) {
    if (!nombre[0] || !nombre[1]) return -1;
    int a = nombre[0] - 'A', b = nombre[1] - 'A';
    return a >= 0 && a < 26 && b >= 0 && b < 26 ? a * 26 + b : -1;
}

// Construye tres índices auxiliares sin alterar la posición alfabética de las personas.
int preparar(Padron *p, int copias, int sesgado) {
    *p = (Padron){0};
    if (copias < 1 || copias > 10000) return 0;
    p->n = 12 * copias;
    p->capacidad = 1;
    while (p->capacidad < 2 * p->n) p->capacidad *= 2;
    p->personas = malloc((size_t)p->n * sizeof *p->personas);
    p->por_id = malloc((size_t)p->n * sizeof *p->por_id);
    p->tabla = malloc((size_t)p->capacidad * sizeof *p->tabla);
    if (!p->personas || !p->por_id || !p->tabla) { liberar(p); return 0; }
    for (int i = 0; i < 676; i++) p->inicio[i] = -1;
    for (int i = 0; i < p->capacidad; i++) p->tabla[i] = -1;
    for (int i = 0; i < p->n; i++) {
        long long k = (p->n - 1 - i + p->n / 3) % p->n;
        long long id = 1000 + (sesgado ? k * k : 7 * k);
        const char *nombre = nombres[i / copias];
        p->personas[i] = (Persona){nombre, id};
        p->por_id[i] = (Clave){id, i};
        int region = prefijo(nombre);
        if (p->inicio[region] == -1) p->inicio[region] = i;
        p->fin[region] = i + 1;
        int casilla = (int)(id % p->capacidad);
        while (p->tabla[casilla] != -1) casilla = (casilla + 1) % p->capacidad;
        p->tabla[casilla] = i;
    }
    qsort(p->por_id, (size_t)p->n, sizeof *p->por_id, comparar_id);
    return 1;
}

// Libera únicamente memoria propia; los nombres apuntan a literales compartidos.
void liberar(Padron *p) {
    free(p->personas); free(p->por_id); free(p->tabla);
    *p = (Padron){0};
}

// Acceso directo O(1) si la posición es conocida.
const Persona *acceder(const Padron *p, int posicion) {
    return posicion >= 0 && posicion < p->n ? &p->personas[posicion] : NULL;
}

// Recorre todos los registros; la búsqueda no se detiene ante el primer homónimo.
Rango lineal(const Padron *p, const char *nombre) {
    Rango r = {-1, -1, p->n};
    for (int i = 0; i < p->n; i++) {
        if (strcmp(p->personas[i].nombre, nombre) == 0) {
            if (r.inicio == -1) r.inicio = i;
            r.fin = i + 1;
        }
    }
    return r;
}

// Dos búsquedas de frontera devuelven el intervalo semiabierto de homónimos.
static Rango limites(const Padron *p, const char *nombre, int desde, int hasta) {
    int pasos = 0, a = desde, b = hasta;
    while (a < b) {
        int m = a + (b - a) / 2;
        pasos++;
        if (strcmp(p->personas[m].nombre, nombre) < 0) a = m + 1;
        else b = m;
    }
    int primero = a;
    a = desde; b = hasta;
    while (a < b) {
        int m = a + (b - a) / 2;
        pasos++;
        if (strcmp(p->personas[m].nombre, nombre) <= 0) a = m + 1;
        else b = m;
    }
    return primero == a ? (Rango){-1, -1, pasos} : (Rango){primero, a, pasos};
}

Rango binaria(const Padron *p, const char *nombre) {
    return limites(p, nombre, 0, p->n);
}

// Salta a la región alfabética antes de comparar las claves completas.
Rango indexada(const Padron *p, const char *nombre) {
    int k = prefijo(nombre);
    if (k < 0) return binaria(p, nombre);
    return p->inicio[k] < 0 ? (Rango){-1, -1, 0} : limites(p, nombre, p->inicio[k], p->fin[k]);
}

// El orden numérico vive en un índice separado del arreglo de personas.
Hallazgo binaria_id(const Padron *p, long long id) {
    int a = 0, b = p->n - 1, pasos = 0;
    while (a <= b) {
        int m = a + (b - a) / 2;
        pasos++;
        if (p->por_id[m].id == id) return (Hallazgo){p->por_id[m].posicion, pasos};
        if (p->por_id[m].id < id) a = m + 1;
        else b = m - 1;
    }
    return (Hallazgo){-1, pasos};
}

// Estima la posición con aritmética de 64 bits; los pasos cuentan claves inspeccionadas.
// La estimación pierde calidad si las claves no están distribuidas uniformemente.
Hallazgo interpolacion(const Padron *p, long long id) {
    int a = 0, b = p->n - 1, pasos = 0;
    while (a <= b && id >= p->por_id[a].id && id <= p->por_id[b].id) {
        long long min = p->por_id[a].id, max = p->por_id[b].id;
        int m = min == max ? a : a + (int)((id - min) * (b - a) / (max - min));
        pasos++;
        if (p->por_id[m].id == id) return (Hallazgo){p->por_id[m].posicion, pasos};
        if (p->por_id[m].id < id) a = m + 1;
        else b = m - 1;
    }
    return (Hallazgo){-1, pasos};
}

// Resuelve colisiones mediante sondeo lineal, con un límite para evitar ciclos infinitos.
Hallazgo hash(const Padron *p, long long id) {
    int casilla = (int)(id % p->capacidad);
    if (casilla < 0) casilla += p->capacidad;
    for (int pasos = 1; pasos <= p->capacidad; pasos++) {
        int k = p->tabla[casilla];
        if (k == -1) return (Hallazgo){-1, pasos};
        if (p->personas[k].id == id) return (Hallazgo){k, pasos};
        casilla = (casilla + 1) % p->capacidad;
    }
    return (Hallazgo){-1, p->capacidad};
}

// El identificador localiza un registro único y el nombre verifica la coincidencia.
const Persona *combinar(const Padron *p, const char *nombre, long long id) {
    const Persona *persona = acceder(p, hash(p, id).posicion);
    return persona && strcmp(persona->nombre, nombre) == 0 ? persona : NULL;
}

// Salida esperada (sin --medir):
//   Nombre GARCIA ANA: posiciones [4,6)
//   Lineal: 12 comparaciones
//   Binaria: 7 comparaciones
//   Prefijo GA + binaria: 4 comparaciones
//   Identificador uniforme: 1070 -> posicion 5
//   Binaria numerica: 3 comparaciones
//   Interpolacion uniforme: 1 comparaciones
//   Hash: 1 sondeos
//   Interpolacion sesgada: 2 comparaciones
//   Nombre e identificador: GARCIA ANA
//   Acceso directo: posicion 5
//   Consultas ausentes y homonimos: OK
