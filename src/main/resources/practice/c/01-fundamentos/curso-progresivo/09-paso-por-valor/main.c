// Los argumentos se copian; modificar un parámetro entero no cambia la variable del llamador.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
static int duplicar(int valor) { return valor * 2; }
int main(void) {
    int cantidad = 6;
    printf("%d %d\n", cantidad, duplicar(cantidad));
    return 0;
}

// Salida esperada:
// 6 12
