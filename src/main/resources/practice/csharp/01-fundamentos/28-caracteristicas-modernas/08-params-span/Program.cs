// params ReadOnlySpan<T> admite varios argumentos sin exigir un arreglo explícito al llamador.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Sumar(params ReadOnlySpan<int> valores)
{
    int total = 0;
    foreach (int valor in valores)
        total += valor;
    return total;
}

Console.WriteLine(Sumar(2, 3, 5));
Console.WriteLine(Sumar());

// Salida esperada:
// 10
// 0
