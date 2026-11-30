// Devolver desde un bucle detiene la búsqueda en la primera coincidencia; -1
// indica ausencia.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int PrimerPico(int[] a)
{
    for (int i = 1; i < a.Length - 1; i++)
        if (a[i] > a[i - 1] && a[i] > a[i + 1]) return i;
    return -1;
}
Console.WriteLine(PrimerPico(new[] { 3, 9, 4, 8, 2 }));
Console.WriteLine(PrimerPico(new[] { 1, 2, 3 }));

// Salida esperada:
// 1
// -1
