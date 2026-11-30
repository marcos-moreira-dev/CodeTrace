// Una pila recupera los elementos en orden inverso al de inserción (LIFO).
// Compilar: dotnet build
// Ejecutar: dotnet run

var pila = new Stack<int>();
foreach (int n in new[] { 8, 3, 6 }) pila.Push(n);
while (pila.Count > 0) Console.WriteLine(pila.Pop());

// Salida esperada:
// 6
// 3
// 8
