// Leer dos archivos y escribir sus contenidos concatenados
// conserva el orden de las fuentes.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllText("uno.txt", "pan\n");
File.WriteAllText("dos.txt", "leche\n");
File.WriteAllText("union.txt", File.ReadAllText("uno.txt") + File.ReadAllText("dos.txt"));
Console.Write(File.ReadAllText("union.txt"));

// Salida esperada:
// pan
// leche
