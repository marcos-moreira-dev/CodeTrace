// El caso base detiene la recursión antes de realizar otra llamada.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Cuenta(int n)
{
    if (n == 0) return;
    Console.WriteLine(n);
    Cuenta(n - 1);
}

Cuenta(3);

// Salida esperada:
// 3
// 2
// 1
