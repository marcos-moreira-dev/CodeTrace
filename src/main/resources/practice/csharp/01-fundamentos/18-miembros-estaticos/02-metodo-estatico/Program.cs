// Un método estático se invoca mediante el nombre de la clase.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine(Calculo.Doble(5));

static class Calculo
{
    public static int Doble(int n) => n * 2;
}

// Salida esperada:
// 10
