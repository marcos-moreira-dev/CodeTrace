// Dos variables conservan términos consecutivos de la sucesión.
// Compilar: dotnet build
// Ejecutar: dotnet run

int a = 0;
int b = 1;
int suma = 0;
for (int i = 0; i < 7; i++)
{
    suma += a;
    int siguiente = a + b;
    a = b;
    b = siguiente;
}
Console.WriteLine(suma);

// Salida esperada:
// 20
