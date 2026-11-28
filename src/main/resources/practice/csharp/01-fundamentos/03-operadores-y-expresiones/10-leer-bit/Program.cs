// Desplazar y aplicar una máscara de uno aísla el bit de una posición.
// Compilar: dotnet build
// Ejecutar: dotnet run

int valor = 22;
int posicion = 2;
Console.WriteLine((valor >> posicion) & 1);

// Salida esperada:
// 1
