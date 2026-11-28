// La composición delega trabajo a un objeto contenido en otro.
// Compilar: dotnet build
// Ejecutar: dotnet run

Auto auto = new Auto();
Console.WriteLine(auto.Encender());

class Motor
{
    public string Encender() => "Activo";
}
class Auto
{
    private Motor motor = new Motor();
    public string Encender() => motor.Encender();
}

// Salida esperada:
// Activo
