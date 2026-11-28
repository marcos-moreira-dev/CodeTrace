// Asignar un arreglo a otra variable comparte el mismo objeto.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] original = { 1, 2 };
int[] alias = original;
alias[0] = 9;
Console.WriteLine(original[0]);

// Salida esperada:
// 9
