// Los límites de la región pendiente se reducen
// tras completar cada lado de la espiral.
// Compilar: dotnet build
// Ejecutar: dotnet run

const int n = 3;
int[,] matriz = new int[n, n];
int arriba = 0, abajo = n - 1, izquierda = 0, derecha = n - 1, valor = 1;
while (arriba <= abajo && izquierda <= derecha)
{
    for (int i = arriba; i <= abajo; i++) matriz[i, derecha] = valor++;
    derecha--;
    for (int j = derecha; j >= izquierda; j--) matriz[abajo, j] = valor++;
    abajo--;
    if (izquierda <= derecha)
    {
        for (int i = abajo; i >= arriba; i--) matriz[i, izquierda] = valor++;
        izquierda++;
    }
    if (arriba <= abajo)
    {
        for (int j = izquierda; j <= derecha; j++) matriz[arriba, j] = valor++;
        arriba++;
    }
}
for (int i = 0; i < n; i++)
{
    for (int j = 0; j < n; j++)
    {
        if (j > 0) Console.Write(" ");
        Console.Write(matriz[i, j]);
    }
    Console.WriteLine();
}

// Salida esperada:
// 7 8 1
// 6 9 2
// 5 4 3
