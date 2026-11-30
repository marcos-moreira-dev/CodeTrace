// Convert.ToString puede representar un entero en base 2, 8, 10 o 16.
// Compilar: dotnet build
// Ejecutar: dotnet run

int numero = 13;
Console.WriteLine(Convert.ToString(numero, 2));
Console.WriteLine(Convert.ToString(numero, 16));

// Salida esperada:
// 1101
// d
