// Dos arreglos tienen el mismo contenido si coinciden su longitud y sus
// elementos en orden.
// Compilar: dotnet build
// Ejecutar: dotnet run

int[] a = { 2, 5, 8 };
int[] b = { 2, 5, 8 };
bool iguales = a.Length == b.Length;
for (int i = 0; iguales && i < a.Length; i++)
    iguales = a[i] == b[i];
Console.WriteLine(iguales);

// Salida esperada:
// True
