// && evita evaluar el operando derecho si el izquierdo es falso.
// Compilar: dotnet build
// Ejecutar: dotnet run

int divisor = 0;
if (divisor != 0 && 12 / divisor > 2)
    Console.WriteLine("Válido");
else
    Console.WriteLine("No válido");

// Salida esperada:
// No válido
