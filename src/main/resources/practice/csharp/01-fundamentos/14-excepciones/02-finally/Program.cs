// finally se ejecuta al salir del bloque try, haya o no excepción.
// Compilar: dotnet build
// Ejecutar: dotnet run

try
{
    Console.WriteLine("Trabajo");
}
finally
{
    Console.WriteLine("Fin");
}

// Salida esperada:
// Trabajo
// Fin
