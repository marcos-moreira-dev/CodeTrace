// Un enum define un conjunto de constantes con nombre sobre un tipo entero.
// Compilar: dotnet build
// Ejecutar: dotnet run

Estado estado = Estado.Enviado;
Console.WriteLine(estado);
Console.WriteLine((int)estado);

enum Estado
{
    Pendiente,
    Enviado,
    Entregado
}

// Salida esperada:
// Enviado
// 1
