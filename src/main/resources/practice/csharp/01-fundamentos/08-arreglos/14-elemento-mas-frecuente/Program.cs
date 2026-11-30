// Contar las apariciones de cada candidato permite elegir el más frecuente sin
// colecciones adicionales.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] a = { 6, 3, 6, 2, 6, 3 };
int valor = a[0], mejor = 0;
for (int i = 0; i < a.Length; i++)
{
    int veces = 0;
    for (int j = 0; j < a.Length; j++)
        if (a[j] == a[i]) veces++;
    if (veces > mejor) { mejor = veces; valor = a[i]; }
}
Console.WriteLine(valor);
Console.WriteLine(mejor);

// Salida esperada:
// 6
// 3
