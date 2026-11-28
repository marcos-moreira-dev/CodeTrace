// La cola conserva el orden por niveles.
// Su tamaño inicial delimita cada nivel.
// Compilar: dotnet build
// Ejecutar: dotnet run

var raiz = new Nodo(6, new Nodo(3, new Nodo(2)), new Nodo(9, null, new Nodo(7)));
var cola = new Queue<Nodo>();
cola.Enqueue(raiz);
while (cola.Count > 0)
{
    int cantidad = cola.Count;
    int suma = 0;
    for (int i = 0; i < cantidad; i++)
    {
        Nodo nodo = cola.Dequeue();
        suma += nodo.Valor;
        if (nodo.Izq is not null) cola.Enqueue(nodo.Izq);
        if (nodo.Der is not null) cola.Enqueue(nodo.Der);
    }
    Console.WriteLine(suma);
}
record Nodo(int Valor, Nodo? Izq = null, Nodo? Der = null);

// Salida esperada:
// 6
// 12
// 9
