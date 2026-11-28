// Cada char de C# es una unidad UTF-16; X4
// la representa con cuatro dígitos hexadecimales.
// Compilar: dotnet build
// Ejecutar: dotnet run

string texto = "Sol";
foreach (char c in texto)
    Console.Write($"\\u{(int)c:X4}");
Console.WriteLine();

// Salida esperada:
// \u0053\u006F\u006C
