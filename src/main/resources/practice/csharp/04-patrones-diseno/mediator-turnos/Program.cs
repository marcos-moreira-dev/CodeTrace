// dotnet build
// dotnet run

var central = new Central();
var caja = new Puesto("Caja", central);
_ = new Puesto("Ventanilla", central);
caja.Llamar("Ventanilla", 5);
Console.WriteLine(caja.Llamar("Ausente", 6));

// Salida esperada:
// Ventanilla: Turno 5
// False
