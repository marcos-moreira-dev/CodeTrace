// La división entera elimina dígitos a la derecha; % 10 extrae el último.
// Compilar: dotnet build
// Ejecutar: dotnet run

int codigo = 5836;
int centenas = codigo / 100 % 10;
Console.WriteLine(centenas);

// Salida esperada:
// 8
