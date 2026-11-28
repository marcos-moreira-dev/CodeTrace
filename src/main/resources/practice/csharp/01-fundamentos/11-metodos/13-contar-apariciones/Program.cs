// Un método de conteo recorre la colección y devuelve el total de coincidencias.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Contar(int[] datos, int objetivo)
{
    int total = 0;
    foreach (int dato in datos)
        if (dato == objetivo) total++;
    return total;
}
int[] valores = { 9, 1, 9, 2, 9 };
Console.WriteLine(Contar(valores, 9));
Console.WriteLine(Contar(valores, 5));

// Salida esperada:
// 3
// 0
