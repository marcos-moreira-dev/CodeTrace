// Where con lambda y where en una consulta expresan el mismo filtro.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] datos = { 10, 12, 18, 24, 25 };
var metodo = datos.Where(n => n % 4 == 0 && n % 6 == 0);
var consulta = from n in datos where n % 4 == 0 && n % 6 == 0 select n;
Console.WriteLine(string.Join(", ", metodo));
Console.WriteLine(string.Join(", ", consulta));

// Salida esperada:
// 12, 24
// 12, 24
