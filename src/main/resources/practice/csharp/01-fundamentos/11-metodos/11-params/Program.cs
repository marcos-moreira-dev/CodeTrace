// params permite recibir una cantidad variable de argumentos en un arreglo.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Sumar(params int[] datos)
{
    int total = 0;
    foreach (int n in datos) total += n;
    return total;
}

Console.WriteLine(Sumar(1, 2, 3));

// Salida esperada:
// 6
