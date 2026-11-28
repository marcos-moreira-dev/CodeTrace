// Los argumentos nombrados se vinculan al parámetro por su nombre.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Etiqueta(string nombre, int cantidad)
{
    Console.WriteLine($"{nombre}: {cantidad}");
}

Etiqueta(cantidad: 3, nombre: "Pera");

// Salida esperada:
// Pera: 3
