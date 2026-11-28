// El tamaño de un subárbol incluye su raíz
// y todos los nodos de sus ramas.
// Compilar: dotnet build
// Ejecutar: dotnet run

var raiz = new Nodo(1, new Nodo(2, new Nodo(4)), new Nodo(3));
Contar(raiz, 2);
static int Contar(Nodo? nodo, int objetivo)
{
    if (nodo is null) return 0;
    int cantidad = 1 + Contar(nodo.Izq, objetivo) + Contar(nodo.Der, objetivo);
    if (cantidad == objetivo) Console.WriteLine(nodo.Valor);
    return cantidad;
}
record Nodo(int Valor, Nodo? Izq = null, Nodo? Der = null);

// Salida esperada:
// 2
