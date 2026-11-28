// La composición inyecta la infraestructura concreta sin modificar el caso de uso.
// dotnet build
// dotnet run

var caso = new Reservar(new Memoria());
var reserva = new Reserva("Luna", 10);
Console.WriteLine(caso.Ejecutar(reserva));
Console.WriteLine(caso.Ejecutar(reserva));

// Salida esperada:
// True
// False
