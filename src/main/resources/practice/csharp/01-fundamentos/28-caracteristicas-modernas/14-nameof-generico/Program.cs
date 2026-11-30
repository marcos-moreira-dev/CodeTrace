// nameof puede recibir un tipo genérico abierto; devuelve el nombre sin los argumentos de tipo.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine(nameof(List<>));
Console.WriteLine(nameof(Dictionary<,>));

// Salida esperada:
// List
// Dictionary
