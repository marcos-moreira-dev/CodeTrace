// El diccionario almacena un contador por clave; TryGetValue devuelve cero para un int ausente.
// Compilar: dotnet build
// Ejecutar: dotnet run

var conteos = new Dictionary<int, int>();
foreach (int n in new[] { 8, 2, 8, 5, 2, 8 })
{
    conteos.TryGetValue(n, out int anterior);
    conteos[n] = anterior + 1;
}
foreach (int n in new[] { 2, 5, 8 })
    Console.WriteLine($"{n}: {conteos[n]}");

// Salida esperada:
// 2: 2
// 5: 1
// 8: 3
