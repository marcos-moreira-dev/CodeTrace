// Una expresión lambda define una función anónima compatible con un delegado.
// Compilar: dotnet build
// Ejecutar: dotnet run

Func<int, int> doble = n => n * 2;
Console.WriteLine(doble(6));

// Salida esperada:
// 12
