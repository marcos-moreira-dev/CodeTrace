// Un parámetro out debe recibir un valor antes de que el método termine.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Dividir(int n, out int mitad)
{
    mitad = n / 2;
}

Dividir(8, out int resultado);
Console.WriteLine(resultado);

// Salida esperada:
// 4
