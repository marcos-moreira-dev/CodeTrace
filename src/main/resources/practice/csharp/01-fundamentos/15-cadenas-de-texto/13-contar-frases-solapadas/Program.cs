// Tras una coincidencia, avanzar un carácter
// permite contar coincidencias superpuestas.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Contar(string texto, string frase)
{
    if (frase.Length == 0) return 0;
    int total = 0, inicio = 0;
    while (inicio <= texto.Length - frase.Length)
    {
        int indice = texto.IndexOf(frase, inicio, StringComparison.Ordinal);
        if (indice < 0) break;
        total++;
        inicio = indice + 1;
    }
    return total;
}
Console.WriteLine(Contar("anana", "ana"));
Console.WriteLine(Contar("casa azul casa azul", "casa azul"));

// Salida esperada:
// 2
// 2
