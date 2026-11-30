// Un método puede lanzar una excepción cuando
// su argumento incumple una precondición.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Validar(int valor, int minimo, int maximo)
{
    if (valor < minimo || valor > maximo)
        throw new ArgumentOutOfRangeException(nameof(valor));
    return valor;
}
try
{
    Console.WriteLine(Validar(7, 1, 10));
    Console.WriteLine(Validar(15, 1, 10));
}
catch (ArgumentOutOfRangeException)
{
    Console.WriteLine("Fuera de rango");
}

// Salida esperada:
// 7
// Fuera de rango
