// El factorial de cero es uno; los demás se obtienen multiplicando por el factorial anterior.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Factorial(int n)
{
    if (n == 0) return 1;
    return n * Factorial(n - 1);
}

Console.WriteLine(Factorial(5));

// Salida esperada:
// 120
