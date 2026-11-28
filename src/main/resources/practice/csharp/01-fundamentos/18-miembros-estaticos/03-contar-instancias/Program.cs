// Un campo static pertenece a la clase y se comparte
// entre sus instancias.
// Compilar: dotnet build
// Ejecutar: dotnet run

_ = new Pedido();
_ = new Pedido();
Console.WriteLine(Pedido.Total);

class Pedido
{
    public static int Total;
    public Pedido()
    {
        Total++;
    }
}

// Salida esperada:
// 2
