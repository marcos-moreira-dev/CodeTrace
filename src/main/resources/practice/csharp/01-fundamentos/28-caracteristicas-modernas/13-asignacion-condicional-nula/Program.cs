// ?. permite asignar solo cuando el receptor existe; si es null no evalúa el lado derecho.
// Compilar: dotnet build
// Ejecutar: dotnet run

Caja? vacia = null;
Caja? llena = new Caja();
int llamadas = 0;

int ObtenerValor()
{
    llamadas++;
    return 8;
}

vacia?.Valor = ObtenerValor();
llena?.Valor = ObtenerValor();

Console.WriteLine(llamadas);
Console.WriteLine(llena.Valor);

class Caja
{
    public int Valor { get; set; }
}

// Salida esperada:
// 1
// 8
