// Un patrón de lista compara posiciones; .. permite cualquier cantidad de elementos intermedios.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] valores = [1, 4, 7, 9];

Console.WriteLine(valores is [1, .., 9]);
Console.WriteLine(valores is [2, .., 9]);

// Salida esperada:
// True
// False
