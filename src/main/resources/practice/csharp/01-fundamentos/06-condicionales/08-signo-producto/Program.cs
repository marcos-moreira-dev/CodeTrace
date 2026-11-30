// Una cantidad impar de factores negativos produce un producto negativo.
// Compilar: dotnet build
// Ejecutar: dotnet run

int a = -4;
int b = 7;
int c = -2;
if (a == 0 || b == 0 || c == 0)
    Console.WriteLine("Cero");
else if ((a < 0) ^ (b < 0) ^ (c < 0))
    Console.WriteLine("Negativo");
else
    Console.WriteLine("Positivo");

// Salida esperada:
// Positivo
