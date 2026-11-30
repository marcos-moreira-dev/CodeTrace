// El AND bit a bit conserva los bits activos en ambos operandos.
// Compilar: dotnet build
// Ejecutar: dotnet run

int estado = 0b1011;
int mascara = 0b0010;
Console.WriteLine((estado & mascara) != 0);

// Salida esperada:
// True
