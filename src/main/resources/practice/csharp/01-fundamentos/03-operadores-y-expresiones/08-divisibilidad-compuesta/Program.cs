// El residuo cero indica divisibilidad; && exige ambas condiciones.
// Compilar: dotnet build
// Ejecutar: dotnet run

int cajas = 36;
Console.WriteLine(cajas % 4 == 0 && cajas % 6 == 0);

// Salida esperada:
// True
