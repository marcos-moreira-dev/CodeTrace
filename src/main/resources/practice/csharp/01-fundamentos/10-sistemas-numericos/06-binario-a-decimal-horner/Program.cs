// Multiplicar el acumulador por la base y sumar el nuevo dígito evalúa la
// representación posicional.
// Compilar: dotnet build
// Ejecutar: dotnet run

string bits = "11010";
int valor = 0;
foreach (char bit in bits)
    valor = valor * 2 + (bit - '0');
Console.WriteLine(valor);

// Salida esperada:
// 26
