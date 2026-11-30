// Un delegado referencia métodos compatibles con su firma.
// Compilar: dotnet build
// Ejecutar: dotnet run

Operacion operacion = Doble;
Console.WriteLine(operacion(5));

static int Doble(int n) => n * 2;

delegate int Operacion(int n);

// Salida esperada:
// 10
