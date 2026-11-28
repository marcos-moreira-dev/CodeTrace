sealed class Puesto : IReceptor
{
    private readonly string nombre;
    private readonly Central central;
    public Puesto(string nombre, Central central)
    {
        this.nombre = nombre;
        this.central = central;
        central.Registrar(nombre, this);
    }
    public bool Llamar(string destino, int turno) => central.Enviar(destino, $"Turno {turno}");
    public void Recibir(string mensaje) => Console.WriteLine($"{nombre}: {mensaje}");
}
