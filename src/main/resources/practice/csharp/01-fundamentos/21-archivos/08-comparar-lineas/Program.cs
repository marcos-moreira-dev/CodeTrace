// La comparación por posición cuenta coincidencias
// en archivos de igual número de líneas.
// Compilar: dotnet build
// Ejecutar: dotnet run

File.WriteAllLines("a.txt", new[] { "uno", "dos", "tres" });
File.WriteAllLines("b.txt", new[] { "uno", "DOS", "tres" });
string[] a = File.ReadAllLines("a.txt");
string[] b = File.ReadAllLines("b.txt");
int iguales = 0;
for (int i = 0; i < a.Length; i++)
    if (a[i] == b[i]) iguales++;
Console.WriteLine(iguales);
Console.WriteLine(a.Length - iguales);

// Salida esperada:
// 2
// 1
