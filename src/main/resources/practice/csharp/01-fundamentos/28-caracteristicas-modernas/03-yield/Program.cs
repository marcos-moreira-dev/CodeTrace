// yield return entrega valores de un iterador conforme se solicitan.
// Compilar: dotnet build
// Ejecutar: dotnet run

static IEnumerable<int> Contar()
{
    yield return 1;
    yield return 2;
}

foreach (int n in Contar())
    Console.WriteLine(n);

// Salida esperada:
// 1
// 2
