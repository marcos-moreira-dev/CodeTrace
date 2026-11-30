// Dos recorridos permiten contar primero y filtrar después sin perder el orden original.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = { 7, 4, 7, 9, 4, 4, 2, 2 };
var conteos = new Dictionary<int, int>();
foreach (int n in datos)
{
    conteos.TryGetValue(n, out int cantidad);
    conteos[n] = cantidad + 1;
}
var resultado = new List<int>();
foreach (int n in datos)
    if (conteos[n] % 2 == 0) resultado.Add(n);
Console.WriteLine(string.Join(", ", resultado));

// Salida esperada:
// 7, 7, 2, 2
