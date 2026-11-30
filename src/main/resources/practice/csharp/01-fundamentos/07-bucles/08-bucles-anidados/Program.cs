// El bucle interior se completa por cada vuelta del exterior.
// Compilar: dotnet build
// Ejecutar: dotnet run

for (int fila = 1; fila <= 2; fila++)
    for (int columna = 1; columna <= 2; columna++)
        Console.WriteLine($"{fila} {columna}");

// Salida esperada:
// 1 1
// 1 2
// 2 1
// 2 2
