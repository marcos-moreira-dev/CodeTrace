// ThenBy desempata entre elementos con la misma clave primaria.
// Compilar: dotnet build
// Ejecutar: dotnet run

var libros = new[] { new { Seccion = 2, Titulo = "Luna" },
                    new { Seccion = 1, Titulo = "Sol" },
                    new { Seccion = 1, Titulo = "Mar" } };
var orden = libros.OrderBy(l => l.Seccion).ThenBy(l => l.Titulo, StringComparer.Ordinal);
foreach (var libro in orden) Console.WriteLine(libro.Titulo);

// Salida esperada:
// Mar
// Sol
// Luna
