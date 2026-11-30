// Clone crea una copia superficial del arreglo.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] original = { 1, 2 };
int[] copia = (int[])original.Clone();
copia[0] = 9;
Console.WriteLine(original[0]);

// Salida esperada:
// 1
