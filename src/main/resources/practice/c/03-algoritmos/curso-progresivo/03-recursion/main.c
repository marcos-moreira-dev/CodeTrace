// El caso base termina la recursión; cada llamada reduce el problema.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
// Calcula el factorial por recurrencia, dentro del rango representable por unsigned.
static unsigned factorial(unsigned n) { return n <= 1 ? 1 : n * factorial(n-1); }
// Evalúa la recurrencia con cinco y muestra su resultado.
int main(void) { printf("%u\n", factorial(5)); return 0; }

// Salida esperada:
// 120
