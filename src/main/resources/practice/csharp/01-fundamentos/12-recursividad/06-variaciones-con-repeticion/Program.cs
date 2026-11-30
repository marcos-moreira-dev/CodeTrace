// Cada nivel fija una posición; el caso base
// imprime una secuencia completa.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] secuencia = new int[3];
void Generar(int posicion)
{
    if (posicion == secuencia.Length)
    {
        Console.WriteLine(string.Join(" ", secuencia));
        return;
    }
    for (int valor = 1; valor <= 2; valor++)
    {
        secuencia[posicion] = valor;
        Generar(posicion + 1);
    }
}
Generar(0);

// Salida esperada:
// 1 1 1
// 1 1 2
// 1 2 1
// 1 2 2
// 2 1 1
// 2 1 2
// 2 2 1
// 2 2 2
