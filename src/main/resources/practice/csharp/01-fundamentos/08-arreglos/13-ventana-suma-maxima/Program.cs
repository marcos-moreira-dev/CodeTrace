// Se comparan las sumas de todas las ventanas consecutivas de tamaño fijo.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] a = { 5, -2, 7, 4, 1 };
int k = 2;
int mejor = int.MinValue;
for (int i = 0; i <= a.Length - k; i++)
{
    int suma = 0;
    for (int j = i; j < i + k; j++) suma += a[j];
    if (suma > mejor) mejor = suma;
}
Console.WriteLine(mejor);

// Salida esperada:
// 11
