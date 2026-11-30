// El proxy implementa la misma interfaz y verifica el acceso antes de delegar.
// Compilar: dotnet build
// Ejecutar: dotnet run

IConsulta consulta = new Proxy(new Inventario(), false);
Console.WriteLine(consulta.Leer());
consulta = new Proxy(new Inventario(), true);
Console.WriteLine(consulta.Leer());
interface IConsulta { string Leer(); }
class Inventario : IConsulta { public string Leer() => "12 productos"; }
class Proxy(IConsulta real, bool autorizado) : IConsulta {
    public string Leer() => autorizado ? real.Leer() : "Acceso denegado";
}

// Salida esperada:
// Acceso denegado
// 12 productos
