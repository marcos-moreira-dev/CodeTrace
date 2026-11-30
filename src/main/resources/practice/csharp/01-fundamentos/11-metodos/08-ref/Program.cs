// ref permite al método modificar directamente la variable del llamador.
// Compilar: dotnet build
// Ejecutar: dotnet run

static void Aumentar(ref int n)
{
    n++;
}

int cantidad = 4;
Aumentar(ref cantidad);
Console.WriteLine(cantidad);

// Salida esperada:
// 5
