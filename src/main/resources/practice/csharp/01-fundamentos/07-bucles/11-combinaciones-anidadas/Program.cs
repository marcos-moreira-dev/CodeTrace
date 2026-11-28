// Cada iteración exterior recorre todas las opciones interiores.
// Compilar: dotnet build
// Ejecutar: dotnet run

for (int estante = 1; estante <= 2; estante++)
    for (int caja = 1; caja <= 3; caja++)
        Console.WriteLine($"{estante}-{caja}");

// Salida esperada:
// 1-1
// 1-2
// 1-3
// 2-1
// 2-2
// 2-3
