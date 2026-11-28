// Cada dígito hexadecimal equivale a cuatro bits, incluso si empieza por cero.
// Compilar: dotnet build
// Ejecutar: dotnet run

string hex = "A3";
string simbolos = "0123456789ABCDEF";
foreach (char c in hex)
{
    int valor = simbolos.IndexOf(c);
    Console.Write(Convert.ToString(valor, 2).PadLeft(4, '0'));
}
Console.WriteLine();

// Salida esperada:
// 10100011
