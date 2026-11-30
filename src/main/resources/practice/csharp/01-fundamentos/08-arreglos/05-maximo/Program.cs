// El máximo parcial se actualiza cuando se encuentra un elemento mayor.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = { -4, -2, -7 };
int maximo = datos[0];
foreach (int n in datos)
    if (n > maximo) maximo = n;
Console.WriteLine(maximo);

// Salida esperada:
// -2
