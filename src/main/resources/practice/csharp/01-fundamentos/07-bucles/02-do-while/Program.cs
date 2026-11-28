// do while ejecuta el cuerpo al menos una vez antes de evaluar la condición.
// Compilar: dotnet build
// Ejecutar: dotnet run

int n = 0;
do
{
    Console.WriteLine(n);
    n++;
} while (n < 0);

// Salida esperada:
// 0
