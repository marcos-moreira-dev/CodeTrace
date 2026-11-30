// Una tolerancia absoluta permite comparar resultados aproximados.
// Compilar: dotnet build
// Ejecutar: dotnet run

double a = 0.1 + 0.2;
double b = 0.3;
Console.WriteLine(Math.Abs(a - b) < 0.000001);

// Salida esperada:
// True
