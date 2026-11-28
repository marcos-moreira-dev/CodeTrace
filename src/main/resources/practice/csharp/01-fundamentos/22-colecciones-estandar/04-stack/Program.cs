// Una pila utiliza el orden LIFO: el último elemento añadido sale primero.
// Compilar: dotnet build
// Ejecutar: dotnet run

var pila = new Stack<int>();
pila.Push(1);
pila.Push(2);
Console.WriteLine(pila.Pop());

// Salida esperada:
// 2
