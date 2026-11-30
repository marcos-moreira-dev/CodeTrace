// Una racha se reinicia cuando cambia el valor.
// Se conserva el inicio y la longitud de la mejor.
// Compilar: dotnet build
// Ejecutar: dotnet run

static List<int> Racha(List<int> datos)
{
    int inicio = 0, longitud = 0, actual = 0;
    for (int i = 0; i < datos.Count; i++)
    {
        actual = i > 0 && datos[i] == datos[i - 1] ? actual + 1 : 1;
        if (actual > longitud)
        {
            longitud = actual;
            inicio = i - actual + 1;
        }
    }
    return datos.GetRange(inicio, longitud);
}
Console.WriteLine(string.Join(", ", Racha(new() { 5, 5, 8, 8, 8, 1 })));
Console.WriteLine(Racha(new()).Count);

// Salida esperada:
// 8, 8, 8
// 0
