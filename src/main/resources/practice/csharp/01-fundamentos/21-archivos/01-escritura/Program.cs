// WriteAllText crea o reemplaza un archivo y lo cierra al terminar.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllText("nota.txt", "Hola");
Console.WriteLine("Guardado");

// Salida esperada:
// Guardado
