// Un parámetro de tipo permite reutilizar una clase con distintos tipos de datos.
// Compilar: dotnet build
// Ejecutar: dotnet run

Caja<int> caja = new Caja<int>(7);
Console.WriteLine(caja.Valor);

class Caja<T>
{
    public T Valor { get; }
    public Caja(T valor) => Valor = valor;
}

// Salida esperada:
// 7
