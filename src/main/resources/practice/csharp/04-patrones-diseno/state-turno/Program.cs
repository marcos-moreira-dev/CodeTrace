// El contexto delega el cambio de estado en una implementación de la interfaz.
// Compilar: dotnet build
// Ejecutar: dotnet run

IEstado estado = new Pendiente();
Console.WriteLine(estado.Nombre);
estado = estado.Avanzar();
Console.WriteLine(estado.Nombre);
interface IEstado { string Nombre { get; } IEstado Avanzar(); }
class Pendiente : IEstado {
    public string Nombre => "Pendiente";
    public IEstado Avanzar() => new Atendido();
}
class Atendido : IEstado {
    public string Nombre => "Atendido";
    public IEstado Avanzar() => this;
}

// Salida esperada:
// Pendiente
// Atendido
