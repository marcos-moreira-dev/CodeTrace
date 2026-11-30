// Una clase abstracta no se instancia y puede exigir métodos a sus subclases.
// Compilar: dotnet build
// Ejecutar: dotnet run

Figura figura = new Cuadrado();
Console.WriteLine(figura.Area());

abstract class Figura
{
    public abstract int Area();
}
class Cuadrado : Figura
{
    public override int Area() => 4 * 4;
}

// Salida esperada:
// 16
