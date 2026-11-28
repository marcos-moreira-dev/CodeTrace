// Un método con una sola responsabilidad permite probar y reutilizar su lógica.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Total(int cantidad, int precio) => cantidad * precio;

Console.WriteLine(Total(3, 5));

// Salida esperada:
// 15
