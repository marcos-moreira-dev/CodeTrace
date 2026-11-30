// El índice más uno permite numerar líneas desde uno.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllLines("notas.txt", new[] { "Abrir", "Cerrar" });
string[] lineas = File.ReadAllLines("notas.txt");
for (int i = 0; i < lineas.Length; i++)
    lineas[i] = $"{i + 1}: {lineas[i]}";
File.WriteAllLines("notas.txt", lineas);
Console.Write(File.ReadAllText("notas.txt"));

// Salida esperada:
// 1: Abrir
// 2: Cerrar
