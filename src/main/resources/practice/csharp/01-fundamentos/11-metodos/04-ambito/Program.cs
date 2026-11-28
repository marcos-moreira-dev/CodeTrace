// Una variable local existe dentro de su bloque y no se accede desde fuera.
// Compilar: dotnet build
// Ejecutar: dotnet run

int cantidad = 2;
{
    int precio = 5;
    Console.WriteLine(cantidad * precio);
}
Console.WriteLine(cantidad);

// Salida esperada:
// 10
// 2
