// Probar los valores justo antes y después del umbral verifica las ramas de una condición.
// Compilar: dotnet build
// Ejecutar: dotnet run

static bool EntradaPermitida(int edad) => edad >= 12;
Console.WriteLine(!EntradaPermitida(11));
Console.WriteLine(EntradaPermitida(12));
Console.WriteLine(EntradaPermitida(13));

// Salida esperada:
// True
// True
// True
