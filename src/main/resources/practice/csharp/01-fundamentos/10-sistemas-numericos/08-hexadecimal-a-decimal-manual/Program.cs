// Cada símbolo hexadecimal aporta su índice en el alfabeto de dígitos de base
// dieciséis.
// Compilar: dotnet build
// Ejecutar: dotnet run

string hex = "2B7";
string simbolos = "0123456789ABCDEF";
int valor = 0;
foreach (char c in hex)
    valor = valor * 16 + simbolos.IndexOf(c);
Console.WriteLine(valor);

// Salida esperada:
// 695
