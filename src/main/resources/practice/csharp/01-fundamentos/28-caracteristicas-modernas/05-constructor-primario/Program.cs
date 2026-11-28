// Los parámetros del constructor primario están disponibles en el cuerpo de la clase; no son propiedades automáticamente.
// Compilar: dotnet build
// Ejecutar: dotnet run

var tramo = new Tramo(12, 3);
Console.WriteLine(tramo.Total);

class Tramo(int longitud, int cantidad)
{
    public int Total => longitud * cantidad;
}

// Salida esperada:
// 36
