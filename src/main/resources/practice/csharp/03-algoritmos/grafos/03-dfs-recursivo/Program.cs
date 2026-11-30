// DFS visita cada vecino no visitado antes de regresar.
// El conjunto evita repetir vértices.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[][] grafo = { new[] {1, 2}, new[] {0, 3}, new[] {0}, new[] {1} };
var visitados = new HashSet<int>();
void Recorrer(int v)
{
    if (!visitados.Add(v)) return;
    Console.WriteLine(v);
    foreach (int vecino in grafo[v]) Recorrer(vecino);
}
Recorrer(0);

// Salida esperada:
// 0
// 1
// 3
// 2
