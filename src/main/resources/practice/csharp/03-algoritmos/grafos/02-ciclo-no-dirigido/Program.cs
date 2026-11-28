// En DFS no dirigido, un vecino visitado que no es
// el padre indica un ciclo.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[][] grafo = { new[] {1, 2}, new[] {0, 2}, new[] {0, 1}, Array.Empty<int>() };
bool[] visitado = new bool[grafo.Length];
bool Ciclo(int v, int padre)
{
    visitado[v] = true;
    foreach (int vecino in grafo[v])
    {
        if (vecino == padre) continue;
        if (visitado[vecino] || Ciclo(vecino, v)) return true;
    }
    return false;
}
bool hayCiclo = false;
for (int i = 0; i < grafo.Length && !hayCiclo; i++)
    if (!visitado[i]) hayCiclo = Ciclo(i, -1);
Console.WriteLine(hayCiclo);

// Salida esperada:
// True
