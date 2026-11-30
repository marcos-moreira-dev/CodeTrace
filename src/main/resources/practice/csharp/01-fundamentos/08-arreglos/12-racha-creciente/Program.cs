// Una secuencia creciente consecutiva se reinicia si el siguiente valor no
// supera al anterior.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] a = { 8, 1, 3, 6, 2, 5 };
int longitud = 1, mejor = 1;
for (int i = 1; i < a.Length; i++)
{
    longitud = a[i] > a[i - 1] ? longitud + 1 : 1;
    if (longitud > mejor) mejor = longitud;
}
Console.WriteLine(mejor);

// Salida esperada:
// 3
