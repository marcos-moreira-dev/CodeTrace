// break termina el bucle más cercano de inmediato.
// Compilar: dotnet build
// Ejecutar: dotnet run

for (int i = 1; i <= 5; i++)
{
    if (i == 3) break;
    Console.WriteLine(i);
}

// Salida esperada:
// 1
// 2
