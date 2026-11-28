// La barra invertida se escribe como \\ en un literal
// de carácter ordinario.
// Compilar: dotnet build
// Ejecutar: dotnet run

string ruta = @"casa\cuarto\mesa";
foreach (string parte in ruta.Split('\\'))
    Console.WriteLine(parte);

// Salida esperada:
// casa
// cuarto
// mesa
