// Un campo static pertenece al tipo y se comparte entre instancias.
// Compilar: dotnet build
// Ejecutar: dotnet run

new Contador();
new Contador();
Console.WriteLine(Contador.Total);

class Contador
{
    public static int Total;
    public Contador() => Total++;
}

// Salida esperada:
// 2
