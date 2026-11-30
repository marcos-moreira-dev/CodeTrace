// memmove permite copiar rangos superpuestos sin comportamiento indefinido.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <string.h>
int main(void) {
    char texto[] = "ABCDE";
    memmove(texto + 1, texto, 3);
    puts(texto);
}

// Salida esperada:
// AABCE
