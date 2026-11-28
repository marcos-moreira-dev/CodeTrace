// El método de extensión añade sintaxis de instancia
// sin modificar la clase receptora.
// Compilar: dotnet build
// Ejecutar: dotnet run

using System.Text;
var texto = new StringBuilder("Guayaquil");
Console.WriteLine(texto.Extraer(3, 4));
static class Extensiones
{
    public static StringBuilder Extraer(this StringBuilder texto, int inicio, int longitud)
    {
        return new StringBuilder(texto.ToString(inicio, longitud));
    }
}

// Salida esperada:
// yaqu
