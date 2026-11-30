// Una hoja no tiene hijos. El caso nulo aporta cero al recuento recursivo.
// Compilar: dotnet build
// Ejecutar: dotnet run

var raiz = new Nodo(new Nodo(), new Nodo(new Nodo(), null));
Console.WriteLine(Hojas(raiz));

static int Hojas(Nodo? nodo)
{
    if (nodo is null) return 0;
    if (nodo.Izquierdo is null && nodo.Derecho is null) return 1;
    return Hojas(nodo.Izquierdo) + Hojas(nodo.Derecho);
}

record Nodo(Nodo? Izquierdo = null, Nodo? Derecho = null);

// Salida esperada:
// 2
