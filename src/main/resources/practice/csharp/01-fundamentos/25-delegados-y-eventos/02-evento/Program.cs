// Un evento permite que otros objetos se suscriban a una notificación.
// Compilar: dotnet build
// Ejecutar: dotnet run

var timbre = new Timbre();
timbre.Sonar += () => Console.WriteLine("Aviso");
timbre.Pulsar();

class Timbre
{
    public event Action? Sonar;
    public void Pulsar() => Sonar?.Invoke();
}

// Salida esperada:
// Aviso
