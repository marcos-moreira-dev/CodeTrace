// La sobrecarga distingue métodos por sus parámetros, no por el retorno.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine(Calculo.Sumar(2, 3));
Console.WriteLine(Calculo.Sumar(2, 3, 4));

static class Calculo
{
    public static int Sumar(int a, int b) => a + b;
    public static int Sumar(int a, int b, int c) => a + b + c;
}

// Salida esperada:
// 5
// 9
