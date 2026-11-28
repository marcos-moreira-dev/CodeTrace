// continue salta a la siguiente iteración del bucle.
// Compilar: dotnet build
// Ejecutar: dotnet run

for (int i = 1; i <= 4; i++)
{
    if (i == 2) continue;
    Console.WriteLine(i);
}

// Salida esperada:
// 1
// 3
// 4
