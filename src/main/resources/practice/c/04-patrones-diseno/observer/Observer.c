// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c Observer.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#include "Observer.h"
// Añade una función a la lista fija de suscriptores; ignora altas si la capacidad se agota.
void registrar(CentroEventos *centro, notificar_fn funcion) {
    if (centro->cantidad < 8) centro->suscriptores[centro->cantidad++] = funcion;
}
// Invoca sincrónicamente todas las reacciones registradas sin conocer su comportamiento.
void publicar(const CentroEventos *centro, const char *mensaje) {
    for (int i = 0; i < centro->cantidad; ++i)
        centro->suscriptores[i](mensaje);
}

// Salida esperada:
//   Evento: Factura 001
