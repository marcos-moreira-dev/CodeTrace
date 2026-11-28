// Una lambda puede capturar una variable del ámbito en el que se crea.
// Compilar: dotnet build
// Ejecutar: dotnet run

int factor = 3;
Func<int, int> multiplicar = n => n * factor;
Console.WriteLine(multiplicar(4));

// Salida esperada:
// 12
