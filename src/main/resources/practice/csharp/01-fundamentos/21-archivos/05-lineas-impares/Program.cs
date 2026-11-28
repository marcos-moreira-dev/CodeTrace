// El número de línea empieza en uno; el índice del arreglo en cero.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllLines("lista.txt", new[] { "A", "B", "C", "D" });
string[] lineas = File.ReadAllLines("lista.txt");
for (int i = 0; i < lineas.Length; i += 2)
    Console.WriteLine(lineas[i]);

// Salida esperada:
// A
// C
