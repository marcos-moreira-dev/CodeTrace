// CodeTrace | Referencia: C17
// Compilar: gcc -std=c17 -Wall -Wextra -Wpedantic main.c padron.c -o main.exe
// Ejecutar: main.exe
// Medir: main.exe --medir
// Desde una copia de la carpeta del ejercicio.

#ifndef PADRON_INDEXADO_H
#define PADRON_INDEXADO_H

// El número de orden es la posición; el identificador es una clave independiente.
typedef struct { const char *nombre; long long id; } Persona;
typedef struct { long long id; int posicion; } Clave;
typedef struct { int inicio, fin, comparaciones; } Rango;
typedef struct { int posicion, pasos; } Hallazgo;
typedef struct {
    Persona *personas;
    Clave *por_id;
    int *tabla;
    int n, capacidad;
    int inicio[676], fin[676];
} Padron;

// Construye los índices; devuelve 0 si no puede reservar memoria.
int preparar(Padron *p, int copias, int sesgado);
void liberar(Padron *p);
const Persona *acceder(const Padron *p, int posicion);
Rango lineal(const Padron *p, const char *nombre);
Rango binaria(const Padron *p, const char *nombre);
Rango indexada(const Padron *p, const char *nombre);
Hallazgo binaria_id(const Padron *p, long long id);
Hallazgo interpolacion(const Padron *p, long long id);
Hallazgo hash(const Padron *p, long long id);
const Persona *combinar(const Padron *p, const char *nombre, long long id);
#endif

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
