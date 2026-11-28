// El acumulador conserva el resultado parcial entre iteraciones.
// Compilar: dotnet build
// Ejecutar: dotnet run

int total = 0;
for (int i = 1; i <= 5; i++)
    total += i;
Console.WriteLine(total);

// Salida esperada:
// 15
