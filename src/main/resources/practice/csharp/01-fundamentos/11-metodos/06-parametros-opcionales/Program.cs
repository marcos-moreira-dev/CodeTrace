// Un parámetro opcional usa su valor predeterminado si no recibe argumento.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Avisar(string mensaje, string prefijo = "INFO")
{
    Console.WriteLine($"{prefijo}: {mensaje}");
}

Avisar("Listo");
Avisar("Sin agua", "ALERTA");

// Salida esperada:
// INFO: Listo
// ALERTA: Sin agua
