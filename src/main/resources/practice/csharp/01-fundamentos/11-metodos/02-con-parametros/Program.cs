// Los parámetros reciben los argumentos utilizados al invocar el método.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Saludar(string nombre)
{
    Console.WriteLine($"Hola {nombre}");
}

Saludar("Ana");

// Salida esperada:
// Hola Ana
