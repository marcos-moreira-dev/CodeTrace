// La criba marca múltiplos de cada primo desde su cuadrado.
// Los números no marcados mayores que uno son primos.
// Compilar: dotnet build
// Ejecutar: dotnet run

const int limite = 25;
var compuesto = new bool[limite + 1];
for (int p = 2; p * p <= limite; p++)
    if (!compuesto[p])
        for (int m = p * p; m <= limite; m += p)
            compuesto[m] = true;
for (int n = 2; n <= limite; n++)
    if (!compuesto[n]) Console.WriteLine(n);

// Salida esperada:
// 2
// 3
// 5
// 7
// 11
// 13
// 17
// 19
// 23
