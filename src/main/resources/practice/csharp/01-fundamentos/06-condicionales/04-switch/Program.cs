// switch selecciona un caso según el valor evaluado; break termina el caso.
// Compilar: dotnet build
// Ejecutar: dotnet run

int opcion = 2;
switch (opcion)
{
    case 1: Console.WriteLine("Abrir"); break;
    case 2: Console.WriteLine("Guardar"); break;
    default: Console.WriteLine("Salir"); break;
}

// Salida esperada:
// Guardar
