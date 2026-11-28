// Restringir cada elección al último valor o uno mayor
// evita generar permutaciones de la misma combinación.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = new int[2];
void Generar(int posicion, int minimo)
{
    if (posicion == datos.Length)
    {
        Console.WriteLine(string.Join(" ", datos));
        return;
    }
    for (int valor = minimo; valor <= 4; valor++)
    {
        datos[posicion] = valor;
        Generar(posicion + 1, valor);
    }
}
Generar(0, 1);

// Salida esperada:
// 1 1
// 1 2
// 1 3
// 1 4
// 2 2
// 2 3
// 2 4
// 3 3
// 3 4
// 4 4
