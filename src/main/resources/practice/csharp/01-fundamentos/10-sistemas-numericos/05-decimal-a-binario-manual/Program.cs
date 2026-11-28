// Los restos de divisiones sucesivas por dos forman los dígitos binarios en
// orden inverso.
// Compilar: dotnet build
// Ejecutar: dotnet run

int n = 45;
string binario = "";
do
{
    binario = (n % 2) + binario;
    n /= 2;
} while (n > 0);
Console.WriteLine(binario);

// Salida esperada:
// 101101
