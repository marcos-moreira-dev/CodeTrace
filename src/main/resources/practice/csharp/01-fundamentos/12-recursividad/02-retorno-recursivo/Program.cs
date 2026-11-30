// Cada llamada contribuye al resultado devuelto por la llamada anterior.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Suma(int n)
{
    if (n == 0) return 0;
    return n + Suma(n - 1);
}

Console.WriteLine(Suma(5));

// Salida esperada:
// 15
