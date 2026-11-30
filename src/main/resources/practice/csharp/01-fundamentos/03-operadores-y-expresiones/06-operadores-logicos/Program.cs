// && exige que ambas condiciones sean verdaderas; || exige al menos una.
// Compilar: dotnet build
// Ejecutar: dotnet run

bool tieneLlave = true;
bool puertaAbierta = false;
Console.WriteLine(tieneLlave && puertaAbierta);
Console.WriteLine(tieneLlave || puertaAbierta);

// Salida esperada:
// False
// True
