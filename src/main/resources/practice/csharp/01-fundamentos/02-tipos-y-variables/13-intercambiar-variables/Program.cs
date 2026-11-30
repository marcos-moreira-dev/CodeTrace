// Una variable temporal conserva el valor que se sobrescribirá.
// Compilar: dotnet build
// Ejecutar: dotnet run

int izquierda = 12;
int derecha = 28;
int temporal = izquierda;
izquierda = derecha;
derecha = temporal;
Console.WriteLine(izquierda);
Console.WriteLine(derecha);

// Salida esperada:
// 28
// 12
