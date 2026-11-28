// Un pico interior debe superar a ambos vecinos; los extremos no tienen dos
// vecinos.
// Compilar: dotnet build
// Ejecutar: dotnet run

static bool EsPico(int[] a, int i)
{
    return i > 0 && i < a.Length - 1 && a[i] > a[i - 1] && a[i] > a[i + 1];
}
int[] datos = { 2, 8, 5, 1 };
Console.WriteLine(EsPico(datos, 1));
Console.WriteLine(EsPico(datos, 0));

// Salida esperada:
// True
// False
