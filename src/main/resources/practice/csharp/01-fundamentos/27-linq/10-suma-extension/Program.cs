// IEnumerable permite sumar una secuencia mediante
// una única enumeración, sin exigir una lista.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine(new[] { 3, 8, 5 }.Sumar());
Console.WriteLine(Array.Empty<int>().Sumar());
static class Extensiones
{
    public static int Sumar(this IEnumerable<int> valores)
    {
        int total = 0;
        foreach (int valor in valores) total += valor;
        return total;
    }
}

// Salida esperada:
// 16
// 0
