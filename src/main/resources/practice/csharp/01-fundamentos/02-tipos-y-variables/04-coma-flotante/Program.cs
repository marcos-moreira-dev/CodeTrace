// float usa 32 bits y double 64; f identifica un literal float.
// Compilar: dotnet build
// Ejecutar: dotnet run

float corto = 16777216f;
double amplio = 16777216d;
Console.WriteLine(corto + 1 == corto);
Console.WriteLine(amplio + 1 == amplio);

// Salida esperada:
// True
// False
