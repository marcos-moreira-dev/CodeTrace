// Mantener un mínimo no decreciente evita generar
// permutaciones de una misma combinación.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] seleccion = new int[2];
void Combinar(int nivel, int minimo)
{
    if (nivel == seleccion.Length)
    {
        Console.WriteLine(string.Join(" ", seleccion));
        return;
    }
    for (int i = minimo; i <= 3; i++)
    {
        seleccion[nivel] = i;
        Combinar(nivel + 1, i);
    }
}
Combinar(0, 1);

// Salida esperada:
// 1 1
// 1 2
// 1 3
// 2 2
// 2 3
// 3 3
