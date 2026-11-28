// Una cadena else if ejecuta únicamente la primera rama verdadera.
// Compilar: dotnet build
// Ejecutar: dotnet run

int nota = 8;
if (nota >= 9)
    Console.WriteLine("Excelente");
else if (nota >= 7)
    Console.WriteLine("Aprobado");
else
    Console.WriteLine("Revisar");

// Salida esperada:
// Aprobado
