// El recorrido recursivo visita cada nodo una vez y suma las coincidencias.
// Compilar: dotnet build
// Ejecutar: dotnet run

var raiz = new Nodo(4, new Nodo(8), new Nodo(4, new Nodo(4)));
Console.WriteLine(Contar(raiz, 4));

static int Contar(Nodo? nodo, int buscado)
{
    if (nodo is null) return 0;
    int actual = nodo.Valor == buscado ? 1 : 0;
    return actual + Contar(nodo.Izquierdo, buscado)
                  + Contar(nodo.Derecho, buscado);
}

record Nodo(int Valor, Nodo? Izquierdo = null, Nodo? Derecho = null);

// Salida esperada:
// 3
