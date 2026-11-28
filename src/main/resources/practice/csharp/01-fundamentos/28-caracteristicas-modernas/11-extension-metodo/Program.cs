// Un bloque extension declara miembros para un tipo receptor sin modificar su definición.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine(12.EsMultiploDe(3));
Console.WriteLine(12.EsMultiploDe(5));

static class Enteros
{
    extension(int numero)
    {
        public bool EsMultiploDe(int divisor) =>
            divisor != 0 && numero % divisor == 0;
    }
}

// Salida esperada:
// True
// False
