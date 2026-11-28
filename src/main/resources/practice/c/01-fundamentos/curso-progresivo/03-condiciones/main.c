// El orden de las condiciones permite clasificar intervalos sin solaparlos.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    int nota = 84;
    if (nota >= 90) puts("Excelente");
    else if (nota >= 70) puts("Aprobado");
    else puts("Pendiente");
    return 0;
}

// Salida esperada:
// Aprobado
