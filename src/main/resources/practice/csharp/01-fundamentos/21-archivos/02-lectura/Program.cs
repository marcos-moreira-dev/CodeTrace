// ReadAllText obtiene todo el contenido textual de un archivo.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllText("nota.txt", "Inventario");
Console.WriteLine(File.ReadAllText("nota.txt"));

// Salida esperada:
// Inventario
