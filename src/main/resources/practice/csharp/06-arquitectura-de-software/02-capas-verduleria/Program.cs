// La presentación ensambla las capas y muestra el resultado.
// dotnet build
// dotnet run

var repo = new Repositorio();
repo.Guardar(new Producto("Tomate", 10));
var ventas = new Ventas(repo);
Console.WriteLine($"Stock: {ventas.Vender("Tomate", 3)}");

// Salida esperada:
// Stock: 7
