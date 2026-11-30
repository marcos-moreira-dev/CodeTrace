// Cada elemento selecciona la sobrecarga del visitante que conoce su tipo concreto.
// Compilar: dotnet build
// Ejecutar: dotnet run

IElemento[] catalogo = [new Libro(), new Revista(), new Libro()];
Console.WriteLine(catalogo.Sum(item => item.Aceptar(new Tarifa())));
interface IElemento { int Aceptar(ITarifa visitante); }
interface ITarifa { int Visitar(Libro libro); int Visitar(Revista revista); }
class Libro : IElemento { public int Aceptar(ITarifa v) => v.Visitar(this); }
class Revista : IElemento { public int Aceptar(ITarifa v) => v.Visitar(this); }
class Tarifa : ITarifa {
    public int Visitar(Libro libro) => 3;
    public int Visitar(Revista revista) => 1;
}

// Salida esperada:
// 7
