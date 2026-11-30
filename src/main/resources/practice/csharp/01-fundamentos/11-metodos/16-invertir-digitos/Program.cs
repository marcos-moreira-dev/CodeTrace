// El resto obtiene el último dígito y la división entera lo elimina; se repite
// hasta agotar el número.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Invertir(int n)
{
    int resultado = 0;
    while (n > 0)
    {
        resultado = resultado * 10 + n % 10;
        n /= 10;
    }
    return resultado;
}
Console.WriteLine(Invertir(4712));

// Salida esperada:
// 2174
