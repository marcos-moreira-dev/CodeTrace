// break impide continuar ejecutando las ramas siguientes de switch.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int opcion = 2;
    switch (opcion) {
        case 1: puts("Alta"); break;
        case 2: puts("Consulta"); break;
        default: puts("Salir");
    }
    return 0;
}

// Salida esperada:
// Consulta
