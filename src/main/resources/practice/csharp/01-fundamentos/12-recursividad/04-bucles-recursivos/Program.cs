// Cada nivel recursivo representa un bucle; al llegar al último
// nivel se imprime la combinación completa.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] posiciones = new int[2];
void Generar(int nivel)
{
    if (nivel == posiciones.Length)
    {
        Console.WriteLine(string.Join(" ", posiciones));
        return;
    }
    for (int i = 1; i <= 2; i++)
    {
        posiciones[nivel] = i;
        Generar(nivel + 1);
    }
}
Generar(0);

// Salida esperada:
// 1 1
// 1 2
// 2 1
// 2 2
