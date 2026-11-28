// Una propiedad de extensión permite consultar un valor calculado como miembro del receptor.
// Compilar: dotnet build
// Ejecutar: dotnet run

Console.WriteLine("sol".EsCorta);
Console.WriteLine("ventana".EsCorta);

static class Textos
{
    extension(string texto)
    {
        public bool EsCorta => texto.Length <= 3;
    }
}

// Salida esperada:
// True
// False
