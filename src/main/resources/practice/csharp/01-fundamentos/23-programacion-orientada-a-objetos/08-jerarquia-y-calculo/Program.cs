// Una clase abstracta define un contrato común y cada subtipo concreta su cálculo.
// Compilar: dotnet build
// Ejecutar: dotnet run

Figura[] figuras = { new Rectangulo(6, 4), new Triangulo(6, 4) };
foreach (Figura figura in figuras) Console.WriteLine(figura.Area());

abstract class Figura
{
    public abstract double Area();
}
class Rectangulo(double ancho, double alto) : Figura
{
    public override double Area() => ancho * alto;
}
class Triangulo(double ancho, double alto) : Figura
{
    public override double Area() => ancho * alto / 2;
}

// Salida esperada:
// 24
// 12
