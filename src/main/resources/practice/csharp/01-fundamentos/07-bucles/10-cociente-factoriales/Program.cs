// En el cociente de factoriales se cancelan los factores comunes.
// Compilar: dotnet build
// Ejecutar: dotnet run

int n = 7;
int k = 4;
int producto = 1;
for (int i = k + 1; i <= n; i++)
    producto *= i;
Console.WriteLine(producto);

// Salida esperada:
// 210
