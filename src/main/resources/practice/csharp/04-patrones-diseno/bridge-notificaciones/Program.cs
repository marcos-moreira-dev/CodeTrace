// La abstracción del aviso conserva un canal independiente de su propia jerarquía.
// Compilar: dotnet build
// Ejecutar: dotnet run

ICanal canal = new Consola();
new Aviso(canal).Emitir("Pedido listo");
new Urgente(canal).Emitir("Revisar stock");
interface ICanal { void Enviar(string texto); }
class Consola : ICanal { public void Enviar(string texto) => Console.WriteLine(texto); }
class Aviso(ICanal canal) {
    protected ICanal Canal => canal;
    public virtual void Emitir(string texto) => Canal.Enviar(texto);
}
class Urgente(ICanal canal) : Aviso(canal) {
    public override void Emitir(string texto) => Canal.Enviar("URGENTE: " + texto);
}

// Salida esperada:
// Pedido listo
// URGENTE: Revisar stock
