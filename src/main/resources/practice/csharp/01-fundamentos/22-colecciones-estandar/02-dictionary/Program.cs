// Dictionary<TKey, TValue> asocia claves únicas con valores.
// Compilar: dotnet build
// Ejecutar: dotnet run

var stock = new Dictionary<string, int>();
stock["Pan"] = 5;
stock["Pan"] += 2;
Console.WriteLine(stock["Pan"]);

// Salida esperada:
// 7
