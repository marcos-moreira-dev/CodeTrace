// OR activa un bit; AND con la máscara invertida lo desactiva.
// Compilar: dotnet build
// Ejecutar: dotnet run

int estado = 10;
int mascara = 1 << 2;
Console.WriteLine(estado | mascara);
Console.WriteLine((estado | mascara) & ~mascara);

// Salida esperada:
// 14
// 10
