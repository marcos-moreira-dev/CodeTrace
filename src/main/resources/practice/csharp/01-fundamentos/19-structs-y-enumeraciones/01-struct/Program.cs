// Un struct es un tipo por valor; asignarlo copia sus campos.
// Compilar: dotnet build
// Ejecutar: dotnet run

Punto a = new Punto { X = 3 };
Punto b = a;
b.X = 8;
Console.WriteLine(a.X);

struct Punto
{
    public int X;
}

// Salida esperada:
// 3
