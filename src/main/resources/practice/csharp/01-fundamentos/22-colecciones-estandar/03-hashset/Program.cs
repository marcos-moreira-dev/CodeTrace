// HashSet<T> almacena valores únicos; Add devuelve false si ya existe el elemento.
// Compilar: dotnet build
// Ejecutar: dotnet run

var numeros = new HashSet<int> { 1, 2 };
Console.WriteLine(numeros.Add(2));
Console.WriteLine(numeros.Count);

// Salida esperada:
// False
// 2
