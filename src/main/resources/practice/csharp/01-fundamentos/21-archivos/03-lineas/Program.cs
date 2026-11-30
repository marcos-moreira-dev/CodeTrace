// ReadLines permite recorrer un archivo línea por línea.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllLines("datos.txt", new[] { "Pan", "Leche" });
foreach (string linea in File.ReadLines("datos.txt"))
    Console.WriteLine(linea);

// Salida esperada:
// Pan
// Leche
