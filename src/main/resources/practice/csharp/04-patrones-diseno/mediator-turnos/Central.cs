// El mediador conoce el registro de receptores y centraliza el envío.
interface IReceptor { void Recibir(string mensaje); }
sealed class Central
{
    private readonly Dictionary<string, IReceptor> receptores = new();
    public void Registrar(string nombre, IReceptor receptor) => receptores.Add(nombre, receptor);
    public bool Enviar(string destino, string mensaje)
    {
        if (!receptores.TryGetValue(destino, out var receptor)) return false;
        receptor.Recibir(mensaje);
        return true;
    }
}
