// System.Threading.Lock protege la sección crítica; el incremento compartido no debe ejecutarse simultáneamente.
// Compilar: dotnet build
// Ejecutar: dotnet run

var acceso = new System.Threading.Lock();
int total = 0;

Parallel.For(0, 1000, _ =>
{
    lock (acceso)
    {
        total++;
    }
});

Console.WriteLine(total);

// Salida esperada:
// 1000
