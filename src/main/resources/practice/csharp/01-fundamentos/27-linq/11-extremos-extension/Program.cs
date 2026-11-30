// Una enumeración puede obtener mínimo y máximo
// en una sola pasada; una secuencia vacía no tiene extremos.
// Compilar: dotnet build
// Ejecutar: dotnet run

var (minimo, maximo) = new[] { 7, -2, 5, 12 }.Extremos();
Console.WriteLine(minimo);
Console.WriteLine(maximo);
static class Extensiones
{
    public static (int, int) Extremos(this IEnumerable<int> valores)
    {
        using var cursor = valores.GetEnumerator();
        if (!cursor.MoveNext()) throw new InvalidOperationException();
        int min = cursor.Current, max = cursor.Current;
        while (cursor.MoveNext())
        {
            min = Math.Min(min, cursor.Current);
            max = Math.Max(max, cursor.Current);
        }
        return (min, max);
    }
}

// Salida esperada:
// -2
// 12
