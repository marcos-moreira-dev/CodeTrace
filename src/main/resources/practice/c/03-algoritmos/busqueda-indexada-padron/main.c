// CodeTrace | Referencia: C17
// Compilar: gcc -std=c17 -Wall -Wextra -Wpedantic main.c padron.c -o main.exe
// Ejecutar: main.exe
// Medir: main.exe --medir
// Desde una copia de la carpeta del ejercicio.

#include "padron.h"
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

static const char *const nombre = "GARCIA ANA";

// Las comprobaciones siguen activas incluso con optimización del compilador.
static void comprobar(int condicion) {
    if (!condicion) { fputs("Resultado incorrecto\n", stderr); exit(EXIT_FAILURE); }
}

// Mide tiempo de CPU de 50 consultas y mantiene un resultado observable.
// No compara directamente milisegundos de C con los de una JVM.
static void medir(const Padron *p, const Padron *s, long long id, long long id_sesgado) {
    const char *etiquetas[] = {"Lineal", "Binaria", "Prefijo + binaria", "Binaria ID",
        "Interpolacion uniforme", "Interpolacion sesgada", "Hash"};
    for (int caso = 0; caso < 7; caso++) {
        long long suma = 0;
        clock_t inicio = clock();
        for (int i = 0; i < 50; i++) {
            Rango r;
            switch (caso) {
                case 0: r = lineal(p, nombre); suma += r.fin - r.inicio; break;
                case 1: r = binaria(p, nombre); suma += r.fin - r.inicio; break;
                case 2: r = indexada(p, nombre); suma += r.fin - r.inicio; break;
                case 3: suma += binaria_id(p, id).posicion; break;
                case 4: suma += interpolacion(p, id).posicion; break;
                case 5: suma += interpolacion(s, id_sesgado).posicion; break;
                case 6: suma += hash(p, id).posicion; break;
            }
        }
        printf("%s: %.3f ms (control=%lld)\n", etiquetas[caso],
                1000.0 * (clock() - inicio) / CLOCKS_PER_SEC, suma);
    }
}

// Sin argumentos usa 12 personas; --medir genera 120000 registros para experimentar.
int main(int argc, char **argv) {
    int grande = argc == 2 && strcmp(argv[1], "--medir") == 0;
    int copias = grande ? 10000 : 1, posicion = 5 * copias;
    Padron p = {0}, s = {0};
    clock_t inicio = clock();
    if (!preparar(&p, copias, 0) || !preparar(&s, copias, 1)) {
        liberar(&p); liberar(&s); return EXIT_FAILURE;
    }
    clock_t preparacion = clock() - inicio;
    long long id = acceder(&p, posicion)->id, id_sesgado = acceder(&s, posicion)->id;
    Rango l = lineal(&p, nombre), b = binaria(&p, nombre), r = indexada(&p, nombre);
    Hallazgo bi = binaria_id(&p, id), in = interpolacion(&p, id), h = hash(&p, id);
    Hallazgo is = interpolacion(&s, id_sesgado);
    comprobar(l.inicio == 4 * copias && l.fin == 6 * copias);
    comprobar(l.inicio == b.inicio && l.fin == b.fin && b.inicio == r.inicio && b.fin == r.fin);
    comprobar(bi.posicion == posicion && in.posicion == posicion && h.posicion == posicion
            && is.posicion == posicion);
    comprobar(binaria(&p, "GARCIA ALBA").inicio == -1
            && lineal(&p, "ZZ AUSENTE").inicio == -1 && indexada(&p, "ZZ AUSENTE").inicio == -1);
    comprobar(hash(&p, -1).posicion == -1 && binaria_id(&p, -1).posicion == -1
            && interpolacion(&p, -1).posicion == -1 && !acceder(&p, -1));
    comprobar(combinar(&p, nombre, id) && !combinar(&p, "GARCIA PEDRO", id));
    printf("Nombre %s: posiciones [%d,%d)\n", nombre, l.inicio, l.fin);
    printf("Lineal: %d comparaciones\n", l.comparaciones);
    printf("Binaria: %d comparaciones\n", b.comparaciones);
    printf("Prefijo GA + binaria: %d comparaciones\n", r.comparaciones);
    printf("Identificador uniforme: %lld -> posicion %d\n", id, posicion);
    printf("Binaria numerica: %d comparaciones\n", bi.pasos);
    printf("Interpolacion uniforme: %d comparaciones\n", in.pasos);
    printf("Hash: %d sondeos\n", h.pasos);
    printf("Interpolacion sesgada: %d comparaciones\n", is.pasos);
    printf("Nombre e identificador: %s\n", combinar(&p, nombre, id)->nombre);
    printf("Acceso directo: posicion %d\n", posicion);
    puts("Consultas ausentes y homonimos: OK");
    if (grande) {
        printf("Registros: %d; construir ambos padrones: %.3f ms\n",
                p.n, 1000.0 * preparacion / CLOCKS_PER_SEC);
        printf("Indices por padron: %d claves, %d casillas hash, 1352 limites\n", p.n, p.capacidad);
        printf("Bytes auxiliares de los indices (sin sobrecarga del asignador): %zu\n",
                (size_t)p.n * sizeof *p.por_id + (size_t)p.capacidad * sizeof *p.tabla
                + sizeof p.inicio + sizeof p.fin);
        medir(&p, &s, id, id_sesgado);
    }
    liberar(&p); liberar(&s);
    return EXIT_SUCCESS;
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
