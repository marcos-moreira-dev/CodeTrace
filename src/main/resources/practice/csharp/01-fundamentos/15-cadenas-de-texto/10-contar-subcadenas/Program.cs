// IndexOf permite buscar desde una posición; avanzar
// un carácter cuenta coincidencias solapadas.
// Compilar: dotnet build
// Ejecutar: dotnet run

string texto = "bananana";
string patron = "ana";
int cantidad = 0;
int inicio = 0;
int indice;
while ((indice = texto.IndexOf(patron, inicio, StringComparison.Ordinal)) != -1)
{
    cantidad++;
    inicio = indice + 1;
}
Console.WriteLine(cantidad);

// Salida esperada:
// 3
