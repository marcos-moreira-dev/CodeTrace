// strtol informa dónde terminó la conversión; comprobar el resto evita aceptar texto inválido.
// Compilar: gcc -std=c23 main.c -o main.exe
// Ejecutar: main.exe

#include <stdio.h>
#include <stdlib.h>
#include <errno.h>
int main(void) {
    const char *texto = "42x";
    char *fin;
    errno = 0;
    long numero = strtol(texto, &fin, 10);
    if (errno || fin == texto || *fin != '\0') puts("Invalido");
    else printf("%ld\n", numero);
    return 0;
}

// Salida esperada:
// Invalido
