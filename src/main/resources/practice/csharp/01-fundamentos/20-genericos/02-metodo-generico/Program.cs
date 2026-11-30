// Un método genérico puede inferir su parámetro de tipo a partir del argumento.
// Compilar: dotnet build
// Ejecutar: dotnet run

static T Identidad<T>(T valor) => valor;

Console.WriteLine(Identidad(8));
Console.WriteLine(Identidad("Pan"));

// Salida esperada:
// 8
// Pan
