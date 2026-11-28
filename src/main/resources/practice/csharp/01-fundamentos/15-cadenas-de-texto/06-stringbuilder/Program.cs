// StringBuilder permite modificar un búfer de texto sin crear una cadena por cada cambio.
// Compilar: dotnet build
// Ejecutar: dotnet run

var texto = new System.Text.StringBuilder();
texto.Append("Pan");
texto.Append(" y queso");
Console.WriteLine(texto.ToString());

// Salida esperada:
// Pan y queso
