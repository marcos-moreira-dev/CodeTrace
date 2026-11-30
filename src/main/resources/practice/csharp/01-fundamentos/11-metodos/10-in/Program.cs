// in permite pasar una variable por referencia sin reasignarla dentro del método.
// Compilar: dotnet build
// Ejecutar: dotnet run

static int Doble(in int n) => n * 2;

int valor = 7;
Console.WriteLine(Doble(in valor));

// Salida esperada:
// 14
