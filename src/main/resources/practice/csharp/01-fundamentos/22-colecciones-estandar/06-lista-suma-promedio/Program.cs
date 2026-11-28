// List permite acumular una cantidad de elementos desconocida.
// El promedio divide la suma por el número de elementos.
// Compilar: dotnet build
// Ejecutar: dotnet run
// Entrada de ejemplo:
// 4
// 8
// 12

var datos = new List<int>();
while (true)
{
    string? linea = Console.ReadLine();
    if (string.IsNullOrEmpty(linea)) break;
    datos.Add(int.Parse(linea));
}
int suma = 0;
foreach (int dato in datos) suma += dato;
Console.WriteLine(suma);
if (datos.Count > 0) Console.WriteLine((double)suma / datos.Count);

// Salida esperada:
// 24
// 8
