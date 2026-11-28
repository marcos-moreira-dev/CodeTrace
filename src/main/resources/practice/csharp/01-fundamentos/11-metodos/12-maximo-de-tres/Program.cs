// Componer llamadas a un método permite reutilizar una operación de dos
// argumentos.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Mayor(int a, int b) => a > b ? a : b;
Console.WriteLine(Mayor(Mayor(12, -3), 9));
Console.WriteLine(Mayor(Mayor(-7, -2), -5));
Console.WriteLine(Mayor(Mayor(4, 4), 4));

// Salida esperada:
// 12
// -2
// 4
