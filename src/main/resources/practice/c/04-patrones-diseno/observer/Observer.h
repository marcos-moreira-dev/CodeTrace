// CodeTrace | Referencia: C17 / GCC 13+
// Compilar: gcc -std=c17 -Wall -Wextra main.c Observer.c -o main.exe
// Ejecutar: main.exe
// Desde la carpeta del ejercicio, en una copia.
#ifndef CODETRACE_OBSERVER_H
#define CODETRACE_OBSERVER_H
// Contrato de reacción: un puntero a función recibe el mensaje publicado.
typedef void (*notificar_fn)(const char *mensaje);
// Sujeto observable que almacena hasta ocho callbacks y su cantidad activa.
typedef struct {
    notificar_fn suscriptores[8];
    int cantidad;
} CentroEventos;
// Registra un callback si existe capacidad.
void registrar(CentroEventos *centro, notificar_fn funcion);
// Distribuye un mensaje a los callbacks registrados.
void publicar(const CentroEventos *centro, const char *mensaje);
#endif

// Salida esperada:
//   Evento: Factura 001
