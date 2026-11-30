// El índice puede intervenir en la fórmula que inicializa cada posición.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] valores = new int[6];
for (int i = 0; i < valores.Length; i++)
    valores[i] = 3 * i;
Console.WriteLine(string.Join(" ", valores));

// Salida esperada:
// 0 3 6 9 12 15
