// El sufijo m indica un literal decimal, útil para cantidades monetarias.
// Compilar: dotnet build
// Ejecutar: dotnet run

decimal precio = 2.25m;
int cantidad = 4;
decimal total = precio * cantidad;
Console.WriteLine(total == 9m);

// Salida esperada:
// True
