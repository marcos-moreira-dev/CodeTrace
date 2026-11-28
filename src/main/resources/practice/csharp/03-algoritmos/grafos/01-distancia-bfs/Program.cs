// BFS explora por niveles; en un grafo sin pesos la primera visita da la distancia mínima en aristas.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[][] grafo = { new[] { 1, 2 }, new[] { 0, 3 }, new[] { 0 }, new[] { 1 } };
int[] distancia = { 0, -1, -1, -1 };
var cola = new Queue<int>();
cola.Enqueue(0);
while (cola.Count > 0)
{
    int nodo = cola.Dequeue();
    foreach (int vecino in grafo[nodo])
    {
        if (distancia[vecino] != -1) continue;
        distancia[vecino] = distancia[nodo] + 1;
        cola.Enqueue(vecino);
    }
}
Console.WriteLine(distancia[3]);

// Salida esperada:
// 2
