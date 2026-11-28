// El contador nunca debe ser negativo y debe terminar en cero.
// Compilar: dotnet build
// Ejecutar: dotnet run

static bool Equilibrada(string expresion)
{
    int abiertos = 0;
    foreach (char c in expresion)
    {
        if (c == '(') abiertos++;
        if (c == ')') abiertos--;
        if (abiertos < 0) return false;
    }
    return abiertos == 0;
}
Console.WriteLine(Equilibrada("(x+(y))"));
Console.WriteLine(Equilibrada(")(x("));

// Salida esperada:
// True
// False
