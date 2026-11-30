// List<T> mantiene una secuencia indexada cuya longitud puede cambiar.
// Compilar: dotnet build
// Ejecutar: dotnet run

var frutas = new List<string> { "Pera", "Uva" };
frutas.Add("Mango");
Console.WriteLine(frutas.Count);
Console.WriteLine(frutas[2]);

// Salida esperada:
// 3
// Mango
