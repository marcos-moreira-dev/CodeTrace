// C23 incorpora bool, true y false como palabras clave; no necesita stdbool.h.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
int main(void) {
    bool abierto = true;
    bool stock = false;
    puts(abierto && stock ? "Vender" : "Esperar");
    return 0;
}

// Salida esperada:
// Esperar
