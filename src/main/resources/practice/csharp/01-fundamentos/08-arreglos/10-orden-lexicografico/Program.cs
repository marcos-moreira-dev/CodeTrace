// La primera posición diferente decide el orden; si hay un prefijo común, decide
// la longitud.
// Compilar: dotnet build
// Ejecutar: dotnet run

char[] a = { 'l', 'u', 'z' };
char[] b = { 'l', 'u', 'n', 'a' };
int i = 0;
while (i < a.Length && i < b.Length && a[i] == b[i])
    i++;
bool primero = i == Math.Min(a.Length, b.Length)
    ? a.Length < b.Length : a[i] < b[i];
Console.WriteLine(primero ? "luz" : "luna");

// Salida esperada:
// luna
