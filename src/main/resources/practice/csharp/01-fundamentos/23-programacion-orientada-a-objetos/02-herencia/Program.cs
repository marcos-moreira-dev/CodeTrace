// Una clase derivada hereda los miembros accesibles de su clase base.
// Compilar: dotnet build
// Ejecutar: dotnet run

Caballo caballo = new Caballo();
Console.WriteLine(caballo.Respirar());

class Animal
{
    public string Respirar() => "Respirando";
}
class Caballo : Animal { }

// Salida esperada:
// Respirando
