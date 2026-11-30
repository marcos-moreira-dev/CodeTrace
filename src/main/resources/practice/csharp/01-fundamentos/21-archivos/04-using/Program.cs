// using dispone el recurso al salir de su bloque, incluso si ocurre una excepción.
// Compilar: dotnet build
// Ejecutar: dotnet run

using (var archivo = new StreamWriter("nota.txt"))
{
    archivo.Write("Hola");
}
Console.WriteLine(File.ReadAllText("nota.txt"));

// Salida esperada:
// Hola
