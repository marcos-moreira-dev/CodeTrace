// Un método de extensión es estático; this identifica el tipo receptor.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine("casa".PrimeraMayuscula());

static class TextoExtensiones
{
    public static string PrimeraMayuscula(this string texto)
    {
        if (texto.Length == 0) return texto;
        return char.ToUpperInvariant(texto[0]) + texto[1..];
    }
}

// Salida esperada:
// Casa
