// Una lista como valor permite asociar varios elementos a una misma clave.
// Compilar: dotnet build
// Ejecutar: dotnet run

var estantes = new Dictionary<string, List<string>>();
void Guardar(string seccion, string libro)
{
    if (!estantes.ContainsKey(seccion))
        estantes[seccion] = new List<string>();
    estantes[seccion].Add(libro);
}
Guardar("Historia", "Quito");
Guardar("Historia", "Roma");
Console.WriteLine(string.Join(", ", estantes["Historia"]));

// Salida esperada:
// Quito, Roma
