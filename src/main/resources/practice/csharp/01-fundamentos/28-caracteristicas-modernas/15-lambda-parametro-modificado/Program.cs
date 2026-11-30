// Una lambda con parámetro ref puede omitir el tipo explícito cuando el delegado proporciona ese tipo.
// Compilar: dotnet build
// Ejecutar: dotnet run

Ajuste subir = (ref valor) => valor += 3;
int cantidad = 4;
subir(ref cantidad);
Console.WriteLine(cantidad);

delegate void Ajuste(ref int valor);

// Salida esperada:
// 7
