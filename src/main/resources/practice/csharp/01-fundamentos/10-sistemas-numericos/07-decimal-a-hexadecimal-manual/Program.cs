// En base dieciséis, los restos de 10 a 15 se representan con las letras A a F.
// Compilar: dotnet build
// Ejecutar: dotnet run

int n = 202;
string simbolos = "0123456789ABCDEF";
string resultado = "";
do
{
    resultado = simbolos[n % 16] + resultado;
    n /= 16;
} while (n > 0);
Console.WriteLine(resultado);

// Salida esperada:
// CA
