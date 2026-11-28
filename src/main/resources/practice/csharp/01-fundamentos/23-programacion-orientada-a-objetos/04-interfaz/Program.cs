// Una interfaz define un contrato que las clases pueden implementar.
// Compilar: dotnet build
// Ejecutar: dotnet run

INotificador aviso = new Consola();
aviso.Enviar("Listo");

interface INotificador
{
    void Enviar(string mensaje);
}
class Consola : INotificador
{
    public void Enviar(string mensaje) => Console.WriteLine(mensaje);
}

// Salida esperada:
// Listo
