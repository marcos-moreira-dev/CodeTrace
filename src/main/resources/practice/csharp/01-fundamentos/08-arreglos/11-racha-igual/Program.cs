// Una racha termina cuando cambia el valor. Se guarda la mejor longitud y su
// inicio.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] a = { 4, 4, 1, 7, 7, 7, 2 };
int inicio = 0, longitud = 1, mejorInicio = 0, mejor = 1;
for (int i = 1; i < a.Length; i++)
{
    if (a[i] == a[i - 1]) longitud++;
    else { inicio = i; longitud = 1; }
    if (longitud > mejor) { mejor = longitud; mejorInicio = inicio; }
}
for (int i = mejorInicio; i < mejorInicio + mejor; i++)
    Console.WriteLine(a[i]);

// Salida esperada:
// 7
// 7
// 7
