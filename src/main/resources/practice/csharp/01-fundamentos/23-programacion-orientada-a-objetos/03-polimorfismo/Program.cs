// virtual y override permiten elegir el comportamiento según el tipo real del objeto.
// Compilar: dotnet build
// Ejecutar: dotnet run

Animal animal = new Gato();
Console.WriteLine(animal.Sonido());

class Animal
{
    public virtual string Sonido() => "Sonido";
}
class Gato : Animal
{
    public override string Sonido() => "Miau";
}

// Salida esperada:
// Miau
