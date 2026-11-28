// Recorrer los índices de derecha a izquierda
// invierte una cadena de caracteres simples.
// Compilar: dotnet build
// Ejecutar: dotnet run

string palabra = "nube";
for (int i = palabra.Length - 1; i >= 0; i--)
    Console.Write(palabra[i]);
Console.WriteLine();

// Salida esperada:
// ebun
