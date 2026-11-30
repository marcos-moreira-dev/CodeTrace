// await suspende el método hasta que se completa la tarea sin bloquear necesariamente el hilo.
// Compilar: dotnet build
// Ejecutar: dotnet run

static async Task<int> Obtener()
{
    await Task.Delay(10);
    return 7;
}

Console.WriteLine(await Obtener());

// Salida esperada:
// 7
