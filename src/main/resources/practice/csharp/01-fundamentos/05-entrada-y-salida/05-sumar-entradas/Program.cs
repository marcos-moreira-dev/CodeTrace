// Parse convierte texto de consola en enteros antes de operar.
// Compilar: dotnet build
// Ejecutar: dotnet run

int primero = int.Parse(Console.ReadLine()!);
int segundo = int.Parse(Console.ReadLine()!);
int tercero = int.Parse(Console.ReadLine()!);
Console.WriteLine(primero + segundo + tercero);

// Entrada de ejemplo:
// 4
// 7
// 10
// Salida esperada:
// 21
