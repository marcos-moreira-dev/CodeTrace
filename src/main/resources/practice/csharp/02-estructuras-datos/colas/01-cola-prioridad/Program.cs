// PriorityQueue extrae primero la prioridad numérica menor; admite valores repetidos.
// Compilar: dotnet build
// Ejecutar: dotnet run

var cola = new PriorityQueue<int, int>();
foreach (int n in new[] { 9, 2, 5, 2 }) cola.Enqueue(n, n);
while (cola.Count > 0) Console.WriteLine(cola.Dequeue());

// Salida esperada:
// 2
// 2
// 5
// 9
