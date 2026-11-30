// Un intercambio condicionado deja los valores en orden ascendente.
// Compilar: dotnet build
// Ejecutar: dotnet run

int a = 18;
int b = 9;
if (a > b)
{
    int temporal = a;
    a = b;
    b = temporal;
}
Console.WriteLine(a);
Console.WriteLine(b);

// Salida esperada:
// 9
// 18
